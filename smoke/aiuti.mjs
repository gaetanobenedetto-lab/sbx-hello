// Ciò che serve a tutte le prove. I file in prove/ usano queste tre funzioni.

const base = process.env.SMOKE_BASE;

// Esegue una prova e ne stampa l'esito. Una prova fallisce quando lancia un errore.
export async function prova(nome, passi) {
  try {
    await passi();
    console.log(`OK ${nome}`);
  } catch (errore) {
    console.log(`FALLITA ${nome}: ${String(errore.message).split('\n')[0]}`);
    process.exitCode = 1;
  }
}

// Chiama un'API e controlla stato e messaggio. Con un errore 400 il messaggio non si indica.
export async function chiama(indirizzo, stato, messaggio) {
  const risposta = await fetch(base + indirizzo);
  const corpo = await risposta.json();
  if (risposta.status !== stato) throw new Error(`stato ${risposta.status}, atteso ${stato}`);
  if (messaggio !== undefined && corpo.messaggio !== messaggio) {
    throw new Error(`messaggio "${corpo.messaggio}", atteso "${messaggio}"`);
  }
}

// Apre una pagina in un browser vero, senza finestra. Alla fine salva una schermata con il nome indicato.
export async function conPagina(indirizzo, schermata, passi) {
  const { chromium } = await import(process.env.SMOKE_PLAYWRIGHT);
  const browser = await chromium.launch({
    executablePath: process.env.SMOKE_BROWSER,
    // La sandbox del browser non parte dentro la macchina isolata; si apre solo la nostra applicazione.
    args: ['--no-sandbox', '--no-proxy-server'],
  });
  try {
    const pagina = await browser.newPage({ viewport: { width: 1200, height: 900 } });
    pagina.setDefaultTimeout(15000);
    const errori = [];
    pagina.on('pageerror', (errore) => errori.push(errore.message));
    await pagina.goto(base + indirizzo);
    try {
      await passi(pagina, errori);
    } finally {
      await pagina.screenshot({ path: `${process.env.SMOKE_USCITA}/${schermata}.png` });
    }
  } finally {
    await browser.close();
  }
}
