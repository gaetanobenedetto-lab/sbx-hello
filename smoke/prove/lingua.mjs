// Prova il parametro lingua di /hello tramite API e dalla pagina Swagger.
import { chiama, conPagina, prova } from '../aiuti.mjs';

const query = (parametri) => `/hello?${new URLSearchParams(parametri)}`;

await prova('lingua it saluta in italiano', () => chiama(query({ lingua: 'it' }), 200, 'Ciao world'));
await prova('lingua en saluta in inglese', () => chiama(query({ lingua: 'en' }), 200, 'Hello world'));
await prova('lingua assente usa inglese', () => chiama('/hello', 200, 'Hello world'));
await prova('lingua vuota usa inglese', () => chiama(query({ lingua: '' }), 200, 'Hello world'));
await prova('lingua it senza nome usa world', () => chiama(query({ lingua: 'it' }), 200, 'Ciao world'));

for (const lingua of ['IT', 'fr', '   ']) {
  await prova(`lingua ${JSON.stringify(lingua)} riceve 400`, () => chiama(query({ lingua }), 400));
}

await prova('Swagger propone it ed en con en predefinito', () =>
  conPagina('/swagger-ui/index.html', 'lingua-opzioni', async (p) => {
    const hello = p.locator('.opblock', { has: p.locator('[data-path="/hello"]') });
    await hello.locator('.opblock-summary').click();
    const lingua = hello.locator('.parameters select');
    await lingua.waitFor();
    const opzioni = await lingua.locator('option').evaluateAll((elementi) =>
      elementi.map((opzione) => opzione.value).filter((valore) => valore !== ''));
    if (JSON.stringify(opzioni) !== JSON.stringify(['it', 'en'])) {
      throw new Error(`opzioni ${JSON.stringify(opzioni)}, attese ["it","en"]`);
    }
    if (await lingua.inputValue() !== 'en') throw new Error('valore predefinito diverso da en');
  }));

await prova('Swagger Execute con it mostra il saluto italiano', () =>
  conPagina('/swagger-ui/index.html', 'lingua-execute', async (p) => {
    const hello = p.locator('.opblock', { has: p.locator('[data-path="/hello"]') });
    await hello.locator('.opblock-summary').click();
    await hello.getByRole('button', { name: 'Try it out' }).click();
    await hello.locator('.parameters select').selectOption('it');
    await hello.getByRole('button', { name: 'Execute' }).click();
    await hello.locator('.live-responses-table').getByText('Ciao Anna').first().waitFor();
  }));
