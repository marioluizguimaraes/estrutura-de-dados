# Plano de Testes – Árvore AVL (v2)

Bateria de testes para validar todos os contextos de uma AVL. Ela cobre as quatro rotações na inserção e as quatro na remoção. Também cobre os casos exclusivos da remoção (filho com FB = 0 e rotações em cascata), a parada da propagação do FB, a rotação no meio da árvore, a remoção com 0, 1 e 2 filhos, a busca, os casos de borda e todos os exercícios de inserção e remoção do slide.

## O que mudou em relação à v1

| Item | Mudança |
|---|---|
| T03 | Chaves de busca corrigidas. A árvore do T10 não contém o 30, e a raiz dela é o 70. |
| Bloco 9 | Gabarito corrigido após remover 35: o 60 fica com FB **0**, não −1. |
| S03 | Convenção de altura explicitada (contagem por nós ou por arestas). |
| Bloco 11 | **Novo.** Exercícios do slide: inserir 3, 33, 11 e 9, e remover 22, 31, 12, 7 e 20. |

## Convenções

- **FB = altura(esq) − altura(dir)**, como no slide. Positivo significa que a esquerda está mais alta.
- As árvores aparecem como `chave(FB)`.
- Todo teste traz a **pré-ordem esperada**. Ela identifica unicamente uma ABP, então dá pra comparar direto com a saída do `mostrar`.
- Na remoção com 2 filhos foi assumido o **sucessor** (menor da subárvore direita). Onde o **predecessor** muda o resultado, as duas saídas são indicadas.
- Regras de propagação do slide:
  - **Inserção:** atualiza o FB do antecessor e **para se ele virar 0**.
  - **Remoção:** atualiza o FB do antecessor e **para se ele ficar diferente de 0**.

---

## Bloco 1 – Casos de borda

### T01 – Árvore vazia
- **Construção:** nenhuma.
- **Ações:** `mostrar`, `buscar 10`, `remover 10`.
- **Esperado:**
  - `mostrar` exibe a mensagem de árvore vazia.
  - `buscar 10` retorna "não encontrado".
  - `remover 10` retorna "não existe".
  - Nenhuma operação lança exceção (NullPointer).

### T02 – Duplicata e remoção inexistente
- **Construção:** inserir 20, 10, 30.
- **Ações:** `inserir 20`, `remover 99`.
- **Esperado:** árvore inalterada, com pré-ordem `20(0) 10(0) 30(0)`, e nenhum FB alterado.
- Se o código atualizar FB antes de detectar a duplicata, o erro aparece aqui.

### T03 – Busca
- **Construção:** use a árvore final do T10, com pré-ordem `70(0) 50(0) 20(0) 60(0) 80(-1) 90(0)`.
- **Buscar 70** (raiz), **50** e **80** (nós internos), **20**, **60** e **90** (folhas): deve retornar encontrado.
- **Buscar 5** (menor que todos), **95** (maior que todos) e **55** (entre chaves): deve retornar não encontrado.

---

## Bloco 2 – Inserção: rotações básicas (neto folha, FB = 0)

| Teste | Inserir (árvore vazia) | Rotação | Pré-ordem esperada |
|---|---|---|---|
| T04 | 10, 20, 30 | RES em 10 | `20(0) 10(0) 30(0)` |
| T05 | 30, 20, 10 | RSD em 30 | `20(0) 10(0) 30(0)` |
| T06 | 10, 30, 20 | RDE em 10 | `20(0) 10(0) 30(0)` |
| T07 | 30, 10, 20 | RDD em 30 | `20(0) 10(0) 30(0)` |

Todas devem terminar com a mesma árvore: `20` na raiz e `10` e `30` como filhos.

---

## Bloco 3 – Inserção: rotações que movem subárvore interna

### T08 – RES com subárvore movida (exemplo do slide)
- **Construção:** 32, 31, 35, 33, 36 (sem rotação).
- **Ação:** `inserir 38`.
- **Contexto:** o 32 fica com FB −2 e o filho 35 com −1, então ocorre RES. O 33 deve virar filho direito do 32.

```
        35(0)
       /     \
    32(0)    36(-1)
   /   \        \
 31(0) 33(0)    38(0)
```

**Pré-ordem:** `35(0) 32(0) 31(0) 33(0) 36(-1) 38(0)`

### T09 – RSD com subárvore movida
- **Construção:** 50, 30, 70, 20, 40.
- **Ação:** `inserir 10`.
- **Contexto:** ocorre RSD em 50. O 40 deve virar filho esquerdo do 50.

```
        30(0)
       /     \
    20(1)    50(0)
    /       /    \
  10(0)   40(0)  70(0)
```

**Pré-ordem:** `30(0) 20(1) 10(0) 50(0) 40(0) 70(0)`

---

## Bloco 4 – Rotações duplas com neto FB = +1 e −1

Esse bloco testa de verdade as fórmulas de recálculo do FB, porque o resultado muda conforme o FB do neto.

### T10 – RDE, neto termina com +1 (exemplo do slide)
- **Construção:** 50, 20, 80, 70, 90.
- **Ação:** `inserir 60`.
- **Contexto:** o 50 fica com −2 e o filho 80 com +1, então ocorre RDE.

```
        70(0)
       /     \
    50(0)    80(-1)
   /   \        \
 20(0) 60(0)    90(0)
```

**Pré-ordem:** `70(0) 50(0) 20(0) 60(0) 80(-1) 90(0)`

### T11 – RDE, neto termina com −1
- **Construção:** 50, 20, 80, 70, 90.
- **Ação:** `inserir 75`.

```
        70(0)
       /     \
    50(1)    80(0)
    /       /    \
  20(0)   75(0)  90(0)
```

**Pré-ordem:** `70(0) 50(1) 20(0) 80(0) 75(0) 90(0)`

> Um detalhe para depurar: após a RSD interna em 80, o nó 70 fica temporariamente com FB −2. É normal, e a RES seguinte corrige.

### T12 – RDD, neto termina com +1
- **Construção:** 50, 20, 80, 10, 30.
- **Ação:** `inserir 25`.

```
        30(0)
       /     \
    20(0)    50(-1)
   /   \        \
 10(0) 25(0)    80(0)
```

**Pré-ordem:** `30(0) 20(0) 10(0) 25(0) 50(-1) 80(0)`

### T13 – RDD, neto termina com −1
- **Construção:** 50, 20, 80, 10, 30.
- **Ação:** `inserir 35`.

```
        30(0)
       /     \
    20(1)    50(0)
    /       /    \
  10(0)   35(0)  80(0)
```

**Pré-ordem:** `30(0) 20(1) 10(0) 50(0) 35(0) 80(0)`

---

## Bloco 5 – Propagação do FB e rotação no meio da árvore

### T14 – Parada da propagação (FB do antecessor vira 0)
- **Construção:** 20, 10, 30, 5, deixando 10(+1) e 20(+1).
- **Ação:** `inserir 15`.
- **Contexto:** o 10 vira 0 e a propagação **tem que parar**. O 20 continua +1.

**Pré-ordem:** `20(1) 10(0) 5(0) 15(0) 30(0)`

> Se o 20 aparecer com 0 ou +2, a regra de parada está errada.

### T15 – Rotação fora da raiz (testa religação com o pai)
- **Construção:** 50, 30, 70, 20, 40, 60, 80.
- **Ações:** `inserir 90` e depois `inserir 100`.
- **Contexto:** o 80 fica com −2 e ocorre RES em 80. O 70 precisa passar a apontar para o 90.

```
             50(-1)
          /         \
      30(0)          70(-1)
     /    \         /     \
  20(0)  40(0)   60(0)    90(0)
                         /    \
                      80(0)  100(0)
```

**Pré-ordem:** `50(-1) 30(0) 20(0) 40(0) 70(-1) 60(0) 90(0) 80(0) 100(0)`

### T16 – Sequência do slide
- **Inserir na árvore vazia:** 10, 20, 30, 40, 50, 25, 60, 70, 80, 90.
- **Rotações, nesta ordem:** RES(10), RES(30), RDE(20), RES(40), RES(60), RES(50).

```
              30(-1)
           /          \
       20(0)           70(0)
      /    \         /      \
   10(0)  25(0)   50(0)     80(-1)
                 /    \        \
              40(0)  60(0)     90(0)
```

**Pré-ordem:** `30(-1) 20(0) 10(0) 25(0) 70(0) 50(0) 40(0) 60(0) 80(-1) 90(0)`

---

## Bloco 6 – Remoção: casos básicos

| Teste | Construção | Ação | Contexto | Pré-ordem esperada |
|---|---|---|---|---|
| R01 | 20, 10, 30 | remover 10 | folha, sem rotação | `20(-1) 30(0)` |
| R02 | 20, 10, 30, 40 | remover 10 | folha → RES | `30(0) 20(0) 40(0)` |
| R03 | 20, 10, 30, 5 | remover 30 | folha → RSD | `10(0) 5(0) 20(0)` |
| R04 | 20, 10, 30, 25 | remover 10 | folha → RDE | `25(0) 20(0) 30(0)` |
| R05 | 20, 10, 30, 15 | remover 30 | folha → RDD | `15(0) 10(0) 20(0)` |
| R06 | 20, 10, 30, 40 | remover 30 | nó com 1 filho | `20(0) 10(0) 40(0)` |

---

## Bloco 7 – Remoção: casos que só existem na remoção

### R07 – RES com filho de FB = 0
- **Construção:** 20, 10, 30, 25, 35.
- **Ação:** `remover 10`.
- **Contexto:** o 20 fica com −2 e o filho 30 com **0**, então ocorre RES **simples**, não dupla.

```
      30(1)
     /     \
  20(-1)   35(0)
     \
     25(0)
```

**Pré-ordem:** `30(1) 20(-1) 25(0) 35(0)`

Conferência pelas fórmulas:

- FB_B_novo = −2 + 1 − min(0, 0) = **−1**
- FB_A_novo = 0 + 1 + max(−1, 0) = **+1**

Como a altura da subárvore não mudou, a propagação para aqui.

### R08 – RSD com filho de FB = 0
- **Construção:** 20, 10, 30, 5, 15.
- **Ação:** `remover 30`.

```
      10(-1)
     /     \
   5(0)    20(1)
           /
         15(0)
```

**Pré-ordem:** `10(-1) 5(0) 20(1) 15(0)`

Conferência pelas fórmulas:

- FB_B_novo = 2 − 1 − max(0, 0) = **+1**
- FB_A_novo = 0 − 1 + min(1, 0) = **−1**

### R09 – Duas rotações numa única remoção (cascata)
- **Construção** (nesta ordem, sem nenhuma rotação): 50, 30, 70, 20, 40, 60, 80, 10, 35, 45, 90, 47.

```
                    50(1)
             /                \
         30(-1)                70(-1)
        /      \              /      \
     20(1)     40(-1)      60(0)     80(-1)
     /         /   \                    \
  10(0)     35(0)  45(-1)               90(0)
                      \
                      47(0)
```

- **Ação:** `remover 60`.
- **Contexto:** primeiro ocorre RES em 70, e a altura da subárvore cai. Com isso o 50 fica com +2 e o filho 30 com −1, então ocorre **RDD em 50**.

```
                 40(0)
            /            \
        30(1)            50(0)
       /     \          /     \
    20(1)   35(0)   45(-1)    80(0)
    /                  \      /    \
 10(0)                47(0) 70(0)  90(0)
```

**Pré-ordem:** `40(0) 30(1) 20(1) 10(0) 35(0) 50(0) 45(-1) 47(0) 80(0) 70(0) 90(0)`

> Se o código parar a propagação logo depois da primeira rotação, esse teste falha. Na remoção, se o novo nó raiz da subárvore rotacionada fica com FB 0, a altura diminuiu e **a propagação continua**.

---

## Bloco 8 – Remoção com 2 filhos

Construção comum a R10 e R11: 50, 30, 70, 20, 40, 60, 80 (árvore perfeita).

| Teste | Ação | Com sucessor (pré-ordem) | Com predecessor (pré-ordem) |
|---|---|---|---|
| R10 | remover 30 | `50(0) 40(1) 20(0) 70(0) 60(0) 80(0)` | `50(0) 20(-1) 40(0) 70(0) 60(0) 80(0)` |
| R11 | remover 50 (raiz) | `60(0) 30(0) 20(0) 40(0) 70(-1) 80(0)` | `40(0) 30(1) 20(0) 70(0) 60(0) 80(0)` |

### R12 – Remoção de 2 filhos que gera rotação
- **Construção:** 20, 10, 30, 5, 15.
- **Ação:** `remover 20`.
- **Com sucessor:** o 30 sobe, a raiz fica com +2 e o filho com FB 0, então ocorre RSD.
  - Pré-ordem: `10(-1) 5(0) 30(1) 15(0)`
- **Com predecessor:** o 15 sobe e não há rotação.
  - Pré-ordem: `15(1) 10(1) 5(0) 30(0)`

---

## Bloco 9 – Sequência longa de remoção (Ex2 do slide, com sucessor)

- **Construção:** 30, 20, 50, 10, 25, 40, 70, 35, 60, 80.

```
            30(-1)
          /        \
      20(0)        50(0)
     /    \       /     \
  10(0)  25(0)  40(1)   70(0)
                /      /    \
             35(0)  60(0)  80(0)
```

**Pré-ordem inicial:** `30(-1) 20(0) 10(0) 25(0) 50(0) 40(1) 35(0) 70(0) 60(0) 80(0)`

| Remover | O que acontece | Pré-ordem depois |
|---|---|---|
| 40 | 1 filho, o 35 sobe | `30(-1) 20(0) 10(0) 25(0) 50(-1) 35(0) 70(0) 60(0) 80(0)` |
| 25 | folha, propagação para no 20 | `30(-1) 20(1) 10(0) 50(-1) 35(0) 70(0) 60(0) 80(0)` |
| 50 | 2 filhos, o sucessor 60 sobe | `30(-1) 20(1) 10(0) 60(-1) 35(0) 70(-1) 80(0)` |
| 10 | 30 fica com −2, RES | `60(0) 30(0) 20(0) 35(0) 70(-1) 80(0)` |
| 35 | folha, o 30 vira +1 e a propagação **para** (60 continua 0) | `60(0) 30(1) 20(0) 70(-1) 80(0)` |
| 30 | 1 filho, o 30 vira 0 e o 60 passa para −1 | `60(-1) 20(0) 70(-1) 80(0)` |
| 20 | 60 fica com −2, RES | `70(0) 60(0) 80(0)` |
| 70 | raiz com 2 filhos, o 80 sobe | `80(1) 60(0)` |
| 60 | folha | `80(0)` |

> **Correção da v1:** depois de remover o 35, a subárvore do 30 continua com altura 2 (30 → 20), então o FB do 60 permanece 0. O gabarito anterior (`60(-1)`) violava a regra de parada da remoção.

---

## Bloco 10 – Estresse e complexidade

### S01 – Inserir de 1 a 15 em ordem crescente
Esse é o pior caso de uma ABP comum, que viraria uma lista. A AVL deve formar uma árvore **perfeita**, com 4 níveis e todos os FB iguais a 0.

```
                      8(0)
              /                \
          4(0)                  12(0)
        /      \              /      \
     2(0)      6(0)       10(0)      14(0)
    /   \     /   \      /    \     /    \
  1(0) 3(0) 5(0) 7(0)  9(0) 11(0) 13(0) 15(0)
```

**Pré-ordem:** `8 4 2 1 3 6 5 7 12 10 9 11 14 13 15` (todos com FB 0)

### S02 – Inserir de 15 até 1 em ordem decrescente
O resultado deve ser a mesma pré-ordem do S01, com todos os FB 0.

### S03 – Carga com 100.000 chaves crescentes
- **Convenção de altura:** defina qual é usada antes de conferir.
  - **Contando nós** (folha = 1): o mínimo possível é 17 e o limite AVL é ≈ 1,44 · log₂(n) ≈ 24.
  - **Contando arestas** (folha = 0): o mínimo é 16 e o limite é ≈ 23.
- **Inserção:** a altura obtida deve ficar entre o mínimo e o limite da convenção escolhida.
- **Remoção:** remova todas as chaves em ordem aleatória (use uma seed fixa para reprodutibilidade) e confira que a árvore termina vazia, com tamanho 0.
- **Tempo:** precisa ser de segundos, não de minutos. Se demorar muito, provavelmente as alturas estão sendo recalculadas recursivamente, o que é O(n), em vez de usar só o FB.

---

## Bloco 11 – Exercícios do slide (novo)

### E01 – Inserir 3, 33, 11 e 9 na árvore do slide
- **Construção** (sem rotação): 40, 12, 60, 10, 30, 70, 5, 35.

```
             40(1)
           /       \
       12(0)       60(-1)
      /     \          \
   10(1)   30(-1)      70(0)
   /           \
 5(0)         35(0)
```

**Pré-ordem inicial:** `40(1) 12(0) 10(1) 5(0) 30(-1) 35(0) 60(-1) 70(0)`

| Inserir | O que acontece | Pré-ordem depois |
|---|---|---|
| 3 | 10 fica com +2 e o filho 5 com +1, RSD em 10 (fora da raiz) | `40(1) 12(0) 5(0) 3(0) 10(0) 30(-1) 35(0) 60(-1) 70(0)` |
| 33 | 30 fica com −2 e o filho 35 com +1, **RDE em 30** (fora da raiz) | `40(1) 12(0) 5(0) 3(0) 10(0) 33(0) 30(0) 35(0) 60(-1) 70(0)` |
| 11 | propagação sobe até a raiz, 40 fica com +2 e o filho 12 com +1, **RSD na raiz**; o 33 passa a ser filho esquerdo do 40 | `12(0) 5(-1) 3(0) 10(-1) 11(0) 40(0) 33(0) 30(0) 35(0) 60(-1) 70(0)` |
| 9 | o 10 vira 0 e a propagação para | `12(0) 5(-1) 3(0) 10(0) 9(0) 11(0) 40(0) 33(0) 30(0) 35(0) 60(-1) 70(0)` |

**Árvore final:**

```
                 12(0)
             /           \
         5(-1)            40(0)
        /     \          /     \
     3(0)    10(0)    33(0)    60(-1)
             /   \    /   \       \
          9(0) 11(0) 30(0) 35(0)  70(0)
```

### E02 – Remover 22, 31, 12, 7 e 20 da árvore do slide (com sucessor)
- **Construção** (sem rotação): 8, 3, 20, 2, 6, 11, 29, 7, 10, 12, 24, 32, 9, 22, 31.

```
                 8(-1)
           /               \
       3(-1)               20(0)
      /    \           /           \
   2(0)   6(-1)     11(1)          29(0)
             \      /    \        /     \
            7(0) 10(1)  12(0)  24(1)   32(1)
                 /             /       /
               9(0)         22(0)   31(0)
```

**Pré-ordem inicial:** `8(-1) 3(-1) 2(0) 6(-1) 7(0) 20(0) 11(1) 10(1) 9(0) 12(0) 29(0) 24(1) 22(0) 32(1) 31(0)`

| Remover | O que acontece | Pré-ordem depois |
|---|---|---|
| 22 | folha; o 24 vira 0 (continua) e o 29 vira −1 (para) | `8(-1) 3(-1) 2(0) 6(-1) 7(0) 20(0) 11(1) 10(1) 9(0) 12(0) 29(-1) 24(0) 32(1) 31(0)` |
| 31 | folha; 32 e 29 viram 0 (continua) e o 20 vira +1 (para) | `8(-1) 3(-1) 2(0) 6(-1) 7(0) 20(1) 11(1) 10(1) 9(0) 12(0) 29(0) 24(0) 32(0)` |
| 12 | 11 fica com +2 e o filho 10 com +1, RSD em 11; a altura cai e a propagação continua até a raiz, que vira 0 | `8(0) 3(-1) 2(0) 6(-1) 7(0) 20(0) 10(0) 9(0) 11(0) 29(0) 24(0) 32(0)` |
| 7 | folha; 6 e 3 viram 0 (continua) e o 8 vira −1 (para) | `8(-1) 3(0) 2(0) 6(0) 20(0) 10(0) 9(0) 11(0) 29(0) 24(0) 32(0)` |
| 20 | 2 filhos; o sucessor 24 sobe e o 29 fica com −1 (para) | `8(-1) 3(0) 2(0) 6(0) 24(0) 10(0) 9(0) 11(0) 29(-1) 32(0)` |

**Árvore final:**

```
              8(-1)
          /          \
       3(0)          24(0)
      /    \        /     \
   2(0)   6(0)   10(0)    29(-1)
                 /   \       \
              9(0)  11(0)    32(0)
```

> Com **predecessor**, apenas a última remoção muda: o 12 já não existe, então o predecessor do 20 é o 11. O 10 fica com +1 e a propagação para. Pré-ordem: `8(-1) 3(0) 2(0) 6(0) 11(0) 10(1) 9(0) 29(0) 24(0) 32(0)`

---

## Validação automática

Método para rodar depois de cada operação nos testes. Ele recalcula as alturas de verdade e compara com o FB armazenado. Ajuste os nomes (`No`, `chave`, `esquerda`, `direita`, `fb`) para os da sua classe.

```java
private int validar(No n, Integer min, Integer max) {
    if (n == null) return 0;
    if ((min != null && n.chave <= min) || (max != null && n.chave >= max))
        throw new IllegalStateException("ABP violada em " + n.chave);
    int he = validar(n.esquerda, min, n.chave);
    int hd = validar(n.direita, n.chave, max);
    if (n.fb != he - hd)
        throw new IllegalStateException("FB errado em " + n.chave
            + ": tem " + n.fb + ", deveria " + (he - hd));
    if (Math.abs(n.fb) > 1)
        throw new IllegalStateException("Desbalanceado em " + n.chave);
    return 1 + Math.max(he, hd);
}
```

> Esse método é O(n), então use só nos testes. Não chame ele dentro de inserir ou remover, porque isso quebraria o O(log n) exigido.

> Se a validação estrutural passar e o gabarito divergir, confira o gabarito antes do código: a validação recalcula as alturas reais e é a referência mais confiável.

---

## Resumo de cobertura

| Contexto | Testes |
|---|---|
| Árvore vazia, duplicata, remoção inexistente | T01, T02 |
| Busca (encontrado / não encontrado) | T03 |
| RES / RSD / RDE / RDD na inserção | T04–T07 |
| Rotação simples movendo subárvore interna | T08, T09, E01 |
| Rotação dupla com neto +1 e −1 (fórmulas) | T10–T13 |
| Parada da propagação na inserção | T14, E01 |
| Rotação fora da raiz (religação com o pai) | T15, E01 |
| Sequência mista de inserções | T16, E01 |
| RES / RSD / RDE / RDD na remoção | R02–R05 |
| Remoção de folha e de nó com 1 filho | R01, R06 |
| Rotação com filho FB = 0 (só na remoção) | R07, R08 |
| Duas rotações em cascata numa remoção | R09 |
| Propagação da remoção após rotação | R09, E02 |
| Parada da propagação na remoção | Bloco 9, E02 |
| Remoção com 2 filhos (sucessor/predecessor) | R10–R12, E02 |
| Sequência longa de remoções | Bloco 9, E02 |
| Pior caso de ABP e complexidade O(log n) | S01–S03 |
| Todos os exercícios de inserção e remoção do slide | T08, T10, T16, Bloco 9, E01, E02 |
