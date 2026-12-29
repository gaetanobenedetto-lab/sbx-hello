#!/bin/bash
# Smoke test: compila l'applicazione, la avvia, la prova come farebbe chi la usa e la spegne.
# Uso: ./smoke/prova.sh          Va lanciato in una sandbox o su GitHub, non sul proprio computer.
# Ogni riga del risultato comincia con OK o FALLITA. Finisce con errore se una sola prova fallisce.
# Servono Java, Node 20 o successivo e Chromium o Chrome. SMOKE_USCITA è la cartella delle schermate.
set -euo pipefail
cd "$(dirname "$0")/.."

export SMOKE_USCITA="${SMOKE_USCITA:-/tmp/smoke}"
export SMOKE_BASE=http://localhost:18081   # una porta diversa da quella normale: non si confonde con un'altra copia
versione=1.66.1                            # playwright-core, che comanda il browser
impronta=lP5efAl+gYWinAxY57w9Nmrx84KG5xTxwNkMp+wygEFVXHLLjSIoVqRqW0DgJlLcTdr4qOKjyiyMb3tLHxJBAg==

errore() { echo "ERRORE: $*" >&2; exit 1; }
risponde() { curl -s --noproxy '*' -o /dev/null --max-time 2 "$SMOKE_BASE/hello"; }

lavoro="$(mktemp -d)"
applicazione=
trap '[ -z "$applicazione" ] || kill "$applicazione" 2>/dev/null; rm -rf "$lavoro"' EXIT
rm -rf "$SMOKE_USCITA"
mkdir -p "$SMOKE_USCITA"

prepara_browser() {
  SMOKE_BROWSER="$(command -v chromium || command -v google-chrome)" || errore "manca Chromium o Chrome"
  export SMOKE_BROWSER SMOKE_PLAYWRIGHT="$lavoro/playwright/index.mjs"
  curl -fsS --retry 3 --max-time 60 -o "$lavoro/pacchetto.tgz" \
    "https://registry.npmjs.org/playwright-core/-/playwright-core-$versione.tgz" || errore "playwright-core non scaricato"
  [ "$(openssl dgst -sha512 -binary "$lavoro/pacchetto.tgz" | base64 -w0)" = "$impronta" ] ||
    errore "playwright-core non corrisponde all'impronta attesa"
  mkdir "$lavoro/playwright"
  tar xzf "$lavoro/pacchetto.tgz" --strip-components=1 -C "$lavoro/playwright"
}

avvia_applicazione() {
  risponde && errore "la porta è già occupata: proverei l'applicazione sbagliata"
  ./mvnw -B -ntp -q -DskipTests package || errore "l'applicazione non si compila"
  java -jar target/sbx-hello-*.jar --server.port="${SMOKE_BASE##*:}" >"$SMOKE_USCITA/applicazione.log" 2>&1 &
  applicazione=$!
  for _ in $(seq 60); do
    if risponde; then return; fi
    kill -0 "$applicazione" 2>/dev/null || break
    sleep 1
  done
  tail -20 "$SMOKE_USCITA/applicazione.log" >&2
  errore "l'applicazione non si avvia"
}

prepara_browser
avvia_applicazione

# Ogni file è un programma a sé: se uno si interrompe, gli altri vengono eseguiti lo stesso.
esito=0
for file in smoke/prove/*.mjs; do
  timeout 120 node "$file" 2>&1 | tee -a "$SMOKE_USCITA/esiti.txt" || { echo "FALLITA $file" | tee -a "$SMOKE_USCITA/esiti.txt"; esito=1; }
done
superate="$(grep -c '^OK ' "$SMOKE_USCITA/esiti.txt" || true)"
[ "$superate" -gt 0 ] || errore "nessuna prova eseguita"
[ "$esito" = 0 ] || errore "smoke test fallito"
echo "Smoke test riuscito: $superate prove"
