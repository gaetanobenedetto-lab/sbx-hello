// La pagina Swagger si apre, mostra gli endpoint e i suoi bottoni funzionano.
import { conPagina, prova } from '../aiuti.mjs';

const pagina = '/swagger-ui/index.html';
const attesi = ['/arrivederci', '/buonasera', '/buongiorno', '/hello'];

await prova('la pagina mostra gli endpoint, senza errori', () =>
  conPagina(pagina, 'pagina', async (p, errori) => {
    for (const indirizzo of attesi) await p.locator(`[data-path="${indirizzo}"]`).waitFor();
    if (errori.length > 0) throw new Error(`errore nella pagina: ${errori[0]}`);
  }));

await prova('il parametro nome propone world', () =>
  conPagina(pagina, 'predefinito', async (p) => {
    const hello = p.locator('.opblock', { has: p.locator('[data-path="/hello"]') });
    await hello.locator('.opblock-summary').click();
    await hello.locator('.parameters').getByText('world').first().waitFor();
  }));

await prova('il bottone Execute mostra il saluto', () =>
  conPagina(pagina, 'bottone', async (p) => {
    const hello = p.locator('.opblock', { has: p.locator('[data-path="/hello"]') });
    await hello.locator('.opblock-summary').click();
    await hello.getByRole('button', { name: 'Try it out' }).click();
    await hello.locator('.parameters input').first().fill('Gaia');
    await hello.getByRole('button', { name: 'Execute' }).click();
    await hello.locator('.live-responses-table').getByText('Hello Gaia').first().waitFor();
    await hello.locator('.live-responses-table').scrollIntoViewIfNeeded();
  }));
