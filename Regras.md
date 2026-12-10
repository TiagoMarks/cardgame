# Regras

> Jogo de cartas "push your luck" de mão aberta: todos veem as cartas de todos.
> A essência não está no que temos, mas em saber quando parar e como usar as cartas de ação.

## 1. Objetivo

- O jogo joga-se em várias rondas. A pontuação de cada ronda soma-se à pontuação total do jogador.
- O jogo termina no **fim da ronda** em que pelo menos um jogador atinge **200 pontos ou mais**.
- Ganha o jogador com **mais pontos** no fim dessa ronda final.
- Exemplo: A tem 190 e B tem 185. A faz 11 pontos e para: todos ficam a saber que esta é a última ronda, porque A vai ficar com 201. B precisa de fazer pelo menos 17 pontos (202) para ganhar.
- **Empate** no primeiro lugar: joga-se mais uma ronda com **todos** os jogadores (incluindo os que não chegaram aos 200, que também podem ganhar). Repete-se até haver um vencedor claro.

## 2. Preparação

- Jogadores: mínimo 3, sem máximo (recomendado: até 6).
- Um único baralho, baralhado, de onde todos tiram (a **pilha**), e uma pilha de **descarte**, inicialmente vazia.
- **Quem começa:** na primeira ronda, um jogador aleatório. Nas seguintes, o último jogador a parar ou a rebentar na ronda anterior.
- Não há cartas iniciais: cada jogador vira na sua vez.

## 3. Composição do baralho

O baralho depende do modo escolhido na criação do jogo.

### 3.1 Cartas de número

| Modo | Cartas | Quantidade |
|---|---|---|
| 0–12 (por defeito) | 0 a 12 | cada número N aparece N vezes; o 0 aparece 1 vez (79 cartas) |
| 0–13 | 0 a 13 | igual, mais 13 cartas 13 (92 cartas) |

Exemplo: 1× `0`, 1× `1`, 2× `2`, 3× `3`, 4× `4`, …

**Com efeitos ligados**, há exatamente 3 cartas especiais, e todas as outras são normais (ver secção 9):
- **uma** das cartas `13` (só no modo 0–13);
- **uma** das cartas `7`;
- a carta `0`.

### 3.2 Cartas de ação

| Conjunto | Cartas |
|---|---|
| Regular | 3× FREEZE, 3× FLIP_THREE, 3× SECOND_CHANCE |
| Vengeance | 2× DISCARD, 2× STEAL, 2× JUST_ONE_MORE, 2× FLIP_FOUR, 2× SWAP |

Modos: `REGULAR` (por defeito), `VENGEANCE` ou `REGULAR_AND_VENGEANCE`.
**Second Chance** liga-se e desliga-se à parte: desligada, as SECOND_CHANCE saem do baralho em qualquer modo.
Com Second Chance ligada, as 3 SECOND_CHANCE entram **em todos os modos**, incluindo `VENGEANCE`.

### 3.3 Cartas de modificador

Há uma carta de cada.

| Positivas | Negativas |
|---|---|
| ×2, +2, +4, +6, +8, +10 | /2, −2, −4, −6, −8, −10 |

Modos: `POSITIVE` (por defeito), `NEGATIVE` ou `POSITIVE_AND_NEGATIVE`.

## 4. Turno

Na sua vez, um jogador **ativo** escolhe:
- **Virar** a carta do topo da pilha. A carta vai para a sua mão (à vista de todos) e é resolvida de imediato (ver secções 5, 8 e 9).
- **Parar**: fica com as cartas que tem e torna-se **inativo** até ao fim da ronda.

Depois, a vez passa ao próximo jogador ativo.

## 5. Fim da ronda para um jogador

Um jogador sai da ronda (fica **inativo**) quando:
1. **Para**, por decisão própria ou por um FREEZE. Fica inativo, mas pode continuar a ser alvo de algumas cartas de ação.
2. **Rebenta**: vira uma carta de número com um valor que já tem na mão. Por exemplo, tem `[1] [4] [10] [11]` e vira `[11]`, e rebenta.
   - Exceções: a SECOND_CHANCE (secção 8) e o 13 especial (secção 9).
3. **Completa 7 números diferentes**: por exemplo, tem `[1] [2] [5] [6] [8] [10]` e vira `[3]`. Ganha o bónus de 15 pontos, e a ronda acaba para todos (secção 6).

Quem rebenta faz **0 pontos** na ronda, incluindo os modificadores.

## 6. Fim da ronda

A ronda acaba quando:
- um jogador completa 7 números diferentes; **ou**
- já não há jogadores ativos (todos pararam ou rebentaram).

No fim da ronda, todos os jogadores que não rebentaram pontuam (secção 7). As cartas das mãos vão para o descarte.

## 7. Pontuação da ronda

Ordem do cálculo:
1. **Soma** os valores das cartas de número.
2. Aplica os **modificadores**: primeiro ×2 e /2, depois as somas e subtrações.
3. A divisão **arredonda para baixo**.
4. A pontuação de uma ronda **nunca é negativa** (mínimo 0).
5. Soma o **bónus de 15** se o jogador completou 7 números diferentes. O bónus é sempre o último a contar, depois do mínimo 0.

Exemplo: mão `[1] [3] [5] [7] [8] [10] [11] [/2] [+4]`
→ 1+3+5+7+8+10+11 = **45** → /2 = **22** → +4 = **26** → +15 (bónus) = **41** pontos.

## 8. Cartas de ação

Quem vira uma carta de ação **decide tudo**: o alvo e, no DISCARD, STEAL e SWAP, também qual a carta. O próprio jogador é um alvo válido.

### Regular
| Carta | Momento | Efeito |
|---|---|---|
| FREEZE | INSTANT | Um jogador **ativo** é obrigado a parar. Fica inativo e pontua normalmente. |
| FLIP_THREE | INSTANT | Um jogador **ativo** é obrigado a virar as próximas **3** cartas. |
| SECOND_CHANCE | HOLD_ROUND | Fica guardada na mão. Se o jogador for rebentar, descarta a carta de número repetida **e** esta SECOND_CHANCE, e continua em jogo. |

Um jogador só pode ter **uma** SECOND_CHANCE. Se virar uma segunda, tem de a dar a outro jogador ativo; se não houver jogadores ativos, vai para o descarte. Se todos os outros jogadores ativos já tiverem uma, também vai para o descarte.

### Vengeance
| Carta | Momento | Efeito |
|---|---|---|
| DISCARD | INSTANT | Um jogador é obrigado a descartar uma carta da mão. |
| STEAL | INSTANT | Rouba uma carta a um jogador. |
| JUST_ONE_MORE | INSTANT | Um jogador (**ativo ou inativo**) é obrigado a virar a próxima carta e depois **para** (se não tiver rebentado). |
| FLIP_FOUR | INSTANT | Um jogador é obrigado a virar as próximas **4** cartas. |
| SWAP | INSTANT | Troca duas cartas que estão na mesa (nas mãos dos jogadores). |

STEAL e SWAP **podem fazer rebentar**: receber um número que já se tem rebenta, como se o tivesse virado (a SECOND_CHANCE continua a salvar).

STEAL e SWAP podem levar **qualquer carta** (números, modificadores ou SECOND_CHANCE).

### Ações em cadeia
Todas as cartas são resolvidas **na hora**, incluindo as que saem durante um FLIP_THREE ou FLIP_FOUR: uma carta de ação que saia a meio é resolvida antes da carta seguinte.
Se o jogador rebentar ou completar 7 números a meio, **já não vira as restantes**.

## 9. Efeitos das cartas de número

Só se aplicam com os efeitos ligados (secção 3.1).

| Carta | Momento | Efeito |
|---|---|---|
| 13 especial | HOLD_ROUND | Enquanto a tiver, o jogador pode ter um segundo 13 sem rebentar. |
| 7 especial | INSTANT | O jogador descarta todas as cartas da mão e fica só com este 7. |
| 0 especial | HOLD_ROUND | O jogador faz 0 pontos na ronda, exceto se completar 7 números diferentes (contando com este 0). |

- O 7 especial descarta **tudo** (números, modificadores e SECOND_CHANCE).
- O 0 especial anula **tudo**: 0 no total da ronda, modificadores incluídos (exceto com 7 números diferentes, em que se pontua normalmente).
- O segundo 13 (permitido pelo 13 especial) **não** conta como número diferente para os 7, e um terceiro 13 rebenta.

## 10. Casos especiais

- **Pilha vazia:** o descarte é baralhado e torna-se a nova pilha. As cartas nas mãos dos jogadores ficam onde estão.
- **Sem alvo válido:** a carta de ação vai para o descarte e o efeito perde-se.
- O jogador que vira uma carta de ação é sempre um alvo válido.
- **Pilha e descarte vazios ao mesmo tempo:** a ronda acaba e todos os jogadores que não rebentaram pontuam.
