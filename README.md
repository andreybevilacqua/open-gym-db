# openGym PostgreSQL & Telegram AI Agent

A Java/Spring Boot service backed by PostgreSQL that stores and serves the openGym exercise catalog (`exercises`, ordered step-by-step instructions, muscle mappings, equipment needs, and localized translations) and exposes it to a Telegram bot AI agent so users can query exercises, equipment, target muscles, and step-by-step instructions in chat.

Key components:

* **PostgreSQL Schema:** Normalized tables for exercises, ordered instruction steps (`step_number`), secondary muscles, required equipment, muscle weights, and locale translations, preserving immutable exercise IDs from the openGym catalog.
* **JPA & Spring Data Layer:** Entities and `JpaRepository` interfaces for querying and managing catalog data and translations.
* **Telegram AI Agent Interface:** Connects a Telegram bot to an AI agent backed by the repository layer to answer exercise lookup, filtering, and instruction requests directly in Telegram.