package com.example.gym.db.migration;

import com.bevilacqua.open_gym_db.OpenGymDbApplication;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.flywaydb.core.api.migration.BaseJavaMigration;
import org.flywaydb.core.api.migration.Context;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;

import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class V2__LoadExercisesCatalogue extends BaseJavaMigration {

    private static final String EXERCISE_LOCATION = "classpath*:catalogue/exercises/*.json";

    private static final String UPSERT_EXERCISE_BASE_SQL = """
            INSERT INTO exercises (
                id, name, body_part, equipment, target, category,
                description, instructions, is_hold, per_side, assisted,
                track, machine_kind, female_variant, variant_of,
                text_source, raw_json
            ) VALUES (
                ?, ?, ?, ?, ?, ?,
                ?, ?::jsonb, ?, ?, ?,
                ?, ?, NULL, NULL,
                ?, ?::jsonb
            )
            ON CONFLICT (id) DO UPDATE SET
                name = EXCLUDED.name,
                body_part = EXCLUDED.body_part,
                equipment = EXCLUDED.equipment,
                target = EXCLUDED.target,
                category = EXCLUDED.category,
                description = EXCLUDED.description,
                instructions = EXCLUDED.instructions,
                is_hold = EXCLUDED.is_hold,
                per_side = EXCLUDED.per_side,
                assisted = EXCLUDED.assisted,
                track = EXCLUDED.track,
                machine_kind = EXCLUDED.machine_kind,
                text_source = EXCLUDED.text_source,
                raw_json = EXCLUDED.raw_json
            """;

    private static final String UPDATE_VARIANTS_SQL = """
            UPDATE exercises
               SET female_variant = ?,
                   variant_of = ?
             WHERE id = ?
            """;

    private static final String DELETE_SECONDARY_SQL =
            "DELETE FROM exercise_secondary_muscles WHERE exercise_id = ?";
    private static final String INSERT_SECONDARY_SQL =
            "INSERT INTO exercise_secondary_muscles (exercise_id, muscle) VALUES (?, ?) ON CONFLICT DO NOTHING";

    private static final String DELETE_NEEDS_SQL =
            "DELETE FROM exercise_needs WHERE exercise_id = ?";
    private static final String INSERT_NEEDS_SQL =
            "INSERT INTO exercise_needs (exercise_id, equipment) VALUES (?, ?) ON CONFLICT DO NOTHING";

    private static final String DELETE_MUSCLE_MAP_SQL =
            "DELETE FROM exercise_muscle_map WHERE exercise_id = ?";
    private static final String INSERT_MUSCLE_MAP_SQL =
            "INSERT INTO exercise_muscle_map (exercise_id, muscle, weight) " +
                    "VALUES (?, ?, ?) ON CONFLICT (exercise_id, muscle) DO UPDATE SET weight = EXCLUDED.weight";

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public void migrate(Context context) throws Exception {
        PathMatchingResourcePatternResolver resolver = new PathMatchingResourcePatternResolver();
        Resource[] resources = resolver.getResources(EXERCISE_LOCATION);
        List<JsonNode> nodes = new ArrayList<>(resources.length);
        List<String> rawJsons = new ArrayList<>(resources.length);

        for (Resource resource : resources) {
            if (!resource.isReadable()) {
                continue;
            }
            String raw = resource.getContentAsString(StandardCharsets.UTF_8);
            JsonNode node = objectMapper.readTree(raw);
            if (node != null && node.hasNonNull("id")) {
                nodes.add(node);
                rawJsons.add(raw);
            }
        }

        Connection conn = context.getConnection();
        try (
                PreparedStatement upsertExercise = conn.prepareStatement(UPSERT_EXERCISE_BASE_SQL);
                PreparedStatement deleteSecondary = conn.prepareStatement(DELETE_SECONDARY_SQL);
                PreparedStatement insertSecondary = conn.prepareStatement(INSERT_SECONDARY_SQL);
                PreparedStatement deleteNeeds = conn.prepareStatement(DELETE_NEEDS_SQL);
                PreparedStatement insertNeeds = conn.prepareStatement(INSERT_NEEDS_SQL);
                PreparedStatement deleteMuscleMap = conn.prepareStatement(DELETE_MUSCLE_MAP_SQL);
                PreparedStatement insertMuscleMap = conn.prepareStatement(INSERT_MUSCLE_MAP_SQL)
        ) {
            for (int i = 0; i < nodes.size(); i++) {
                JsonNode doc = nodes.get(i);
                String rawJson = rawJsons.get(i);
                int id = doc.get("id").asInt();

                boolean isHold = doc.path("hold").asBoolean(false);
                String track = textOrNull(doc, "track");
                if (isHold && track != null) {
                    throw new IllegalStateException(
                            "Exercise " + id + " violates chk_track_not_with_hold (hold=true with track=" + track + ")");
                }

                JsonNode instructionsNode = doc.path("instructions");
                String instructionsJson = instructionsNode.isArray()
                        ? objectMapper.writeValueAsString(instructionsNode)
                        : "[]";

                upsertExercise.setInt(1, id);
                upsertExercise.setString(2, requireText(doc, "name", id));
                upsertExercise.setString(3, requireText(doc, "bodyPart", id));
                upsertExercise.setString(4, requireText(doc, "equipment", id));
                upsertExercise.setString(5, requireText(doc, "target", id));
                upsertExercise.setString(6, requireText(doc, "category", id));
                setNullableString(upsertExercise, 7, textOrNull(doc, "description"));
                upsertExercise.setString(8, instructionsJson);
                upsertExercise.setBoolean(9, isHold);
                upsertExercise.setBoolean(10, doc.path("side").asBoolean(false));
                upsertExercise.setBoolean(11, doc.path("assisted").asBoolean(false));
                setNullableString(upsertExercise, 12, track);
                setNullableString(upsertExercise, 13, textOrNull(doc, "machineKind"));
                setNullableString(upsertExercise, 14, textOrNull(doc, "textSource"));
                upsertExercise.setString(15, rawJson);
                upsertExercise.addBatch();

                deleteSecondary.setInt(1, id);
                deleteSecondary.addBatch();
                JsonNode secondaryMuscles = doc.path("secondaryMuscles");
                if (secondaryMuscles.isArray()) {
                    for (JsonNode m : secondaryMuscles) {
                        String muscle = m.asText("").trim();
                        if (!muscle.isEmpty()) {
                            insertSecondary.setInt(1, id);
                            insertSecondary.setString(2, muscle);
                            insertSecondary.addBatch();
                        }
                    }
                }

                deleteNeeds.setInt(1, id);
                deleteNeeds.addBatch();
                JsonNode needs = doc.path("needs");
                if (needs.isArray()) {
                    for (JsonNode n : needs) {
                        String eq = n.asText("").trim();
                        if (!eq.isEmpty()) {
                            insertNeeds.setInt(1, id);
                            insertNeeds.setString(2, eq);
                            insertNeeds.addBatch();
                        }
                    }
                }

                deleteMuscleMap.setInt(1, id);
                deleteMuscleMap.addBatch();
                JsonNode muscleMap = doc.path("muscleMap");
                if (muscleMap.isObject()) {
                    Iterator> fields = muscleMap.fields();
                    while (fields.hasNext()) {
                        Map.Entry<String, JsonNode> entry = fields.next();
                        String muscle = entry.getKey().trim();
                        if (!muscle.isEmpty() && entry.getValue().isNumber()) {
                            BigDecimal weight = entry.getValue().decimalValue();
                            insertMuscleMap.setInt(1, id);
                            insertMuscleMap.setString(2, muscle);
                            insertMuscleMap.setBigDecimal(3, weight);
                            insertMuscleMap.addBatch();
                        }
                    }
                }
            }

            upsertExercise.executeBatch();
            deleteSecondary.executeBatch();
            insertSecondary.executeBatch();
            deleteNeeds.executeBatch();
            insertNeeds.executeBatch();
            deleteMuscleMap.executeBatch();
            insertMuscleMap.executeBatch();
        }

        try (PreparedStatement updateVariants = conn.prepareStatement(UPDATE_VARIANTS_SQL)) {
            for (JsonNode doc : nodes) {
                int id = doc.get("id").asInt();
                Integer femaleVariant = intOrNull(doc, "femaleVariant");
                Integer variantOf = intOrNull(doc, "variantOf");

                setNullableInt(updateVariants, 1, femaleVariant);
                setNullableInt(updateVariants, 2, variantOf);
                updateVariants.setInt(3, id);
                updateVariants.addBatch();
            }
            updateVariants.executeBatch();
        }
    }

    private static String requireText(JsonNode doc, String field, int id) {
        String val = textOrNull(doc, field);
        if (val == null || val.isBlank()) {
            throw new IllegalStateException("Missing required field '" + field + "' in exercise " + id);
        }
        return val;
    }

    private static String textOrNull(JsonNode doc, String field) {
        JsonNode n = doc.get(field);
        if (n == null || n.isNull()) {
            return null;
        }
        String s = n.asText();
        return s.isEmpty() ? null : s;
    }

    private static Integer intOrNull(JsonNode doc, String field) {
        JsonNode n = doc.get(field);
        if (n == null || n.isNull() || !n.canConvertToInt()) {
            return null;
        }
        return n.asInt();
    }

    private static void setNullableString(PreparedStatement ps, int idx, String val) throws SQLException {
        if (val == null) {
            ps.setNull(idx, Types.VARCHAR);
        } else {
            ps.setString(idx, val);
        }
    }

    private static void setNullableInt(PreparedStatement ps, int idx, Integer val) throws SQLException {
        if (val == null) {
            ps.setNull(idx, Types.INTEGER);
        } else {
            ps.setInt(idx, val);
        }
    }
}