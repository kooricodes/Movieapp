MovieApp
========

Simple JavaFX movie rental demo application.

Run locally:

```bash
mvn clean compile exec:java -Dexec.mainClass=Main
```

Notes:
- Uses JavaFX (OpenJFX) via Maven.
- For persistence, add a database (SQLite/H2/Postgres) — not yet configured.
- Avoid committing sensitive files; see `.gitignore`.
