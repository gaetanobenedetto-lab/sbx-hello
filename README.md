# sbx-hello

Piccola applicazione Spring Boot di prova per agenti AI che lavorano in sandbox e consegnano solo tramite pull request.

Serve Java 21 o successivo.

```bash
./mvnw spring-boot:run
```

Poi apri http://localhost:8081/hello oppure http://localhost:8081/hello?nome=Anna

Test: `./mvnw test`. Regole per gli agenti: [AGENTS.md](AGENTS.md).
