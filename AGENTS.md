# Regole per gli agenti

- Rispondi in italiano; anche titolo e descrizione della pull request sono in italiano.
- Lavora sempre su un branch chiamato agent/<nome-agente>/<task>.
- Non scrivere su main e non fare il merge delle pull request.
- Modifica solo ciò che serve al task.
- Esegui i test prima del commit e riporta l'esito nella pull request.
- Scrivi la descrizione della pull request in un file fuori dal repository e usa `gh pr create --body-file`.
- Indica nel messaggio di commit quale agente ha scritto la modifica.
- Non inserire password, token o chiavi nel codice.
- Se il task è ambiguo o non riesci a completarlo, fermati e spiega perché.

## Contesto

- Prima di aggiungere o modificare un endpoint leggi `docs/prodotto.md`: il task può non ripetere quelle regole.
- Se le istruzioni del task indicano una cartella di skill comuni, usa quelle adatte al lavoro.
- In caso di contraddizione vale questo ordine: `AGENTS.md`, `docs/prodotto.md`, task, skill comuni. Segnala la
  contraddizione nella pull request.

## Progetto

Java 21, Spring Boot, Maven Wrapper. Le librerie arrivano solo da Maven Central.

```bash
./mvnw test              # esegue i test
./mvnw spring-boot:run   # avvia su http://localhost:8081
```
