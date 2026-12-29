// Le API rispondono come descritto in docs/prodotto.md.
import { chiama, prova } from '../aiuti.mjs';

const lungo = (lettere) => 'a'.repeat(lettere);

const endpoint = [
  ['/hello', (nome) => `Hello ${nome}`],
  ['/arrivederci', (nome) => `Arrivederci, ${nome}!`],
  ['/buongiorno', (nome) => `Buongiorno, ${nome}!`],
  ['/buonasera', (nome) => `Buonasera, ${nome}!`],
];

for (const [indirizzo, saluto] of endpoint) {
  await prova(`${indirizzo} saluta per nome`, () => chiama(`${indirizzo}?nome=Anna`, 200, saluto('Anna')));
  await prova(`${indirizzo} senza nome usa world`, () => chiama(indirizzo, 200, saluto('world')));
  await prova(`${indirizzo} con nome vuoto usa world`, () => chiama(`${indirizzo}?nome=`, 200, saluto('world')));
  await prova(`${indirizzo} rifiuta un nome di soli spazi`, () => chiama(`${indirizzo}?nome=%20%20`, 400));
  await prova(`${indirizzo} accetta 50 caratteri`, () => chiama(`${indirizzo}?nome=${lungo(50)}`, 200, saluto(lungo(50))));
  await prova(`${indirizzo} rifiuta 51 caratteri`, () => chiama(`${indirizzo}?nome=${lungo(51)}`, 400));
}
