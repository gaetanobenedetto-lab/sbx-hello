# Come deve funzionare il prodotto

`sbx-hello` è un'API che restituisce brevi messaggi rivolti a una persona. Queste regole valgono per ogni endpoint,
anche quando il task non le ripete.

## Regole

1. **Risposta:** JSON con il solo campo `messaggio`, per esempio `{"messaggio":"Hello Anna"}`.
2. **Nome facoltativo:** il parametro si chiama `nome`; se manca si usa `world`.
3. **Nome troppo lungo:** oltre 50 caratteri l'endpoint risponde 400. Un nome di 50 caratteri è valido.
4. **Documentazione:** ogni endpoint ha in Swagger titolo e descrizione propri, in italiano.

## Stato attuale

`/hello` e `/arrivederci` non rispettano ancora la regola 3. Vanno adeguati con un task dedicato, non insieme ad altre
modifiche.
