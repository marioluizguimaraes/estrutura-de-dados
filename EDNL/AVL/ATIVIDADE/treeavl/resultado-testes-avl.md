# Log dos Testes – Árvore AVL

Gerado pelo `Main` a partir do `testes-arvore-avl.md`. Cada ação é registrada assim que executada, com a árvore no formato do `mostrar()` (`chave [FB]`, uma linha por nível) e a pré-ordem no formato `chave(FB)` do plano de testes.

Depois de cada operação também roda a **validação estrutural** (ABP + FB recalculado pelas alturas + |FB| ≤ 1).

---

## T01 – Árvore vazia

### Construção

_nenhuma_

### Ações

**mostrar**

```
(árvore vazia)
```

Pré-ordem: `(vazia)`

Validação estrutural: OK

Esperado: `(vazia)` → ✅ confere

**buscar 10**

Retorno: não encontrado

```
(árvore vazia)
```

Pré-ordem: `(vazia)`

Validação estrutural: OK

Esperado: `não encontrado` → ✅ confere

**remover 10**

Retorno: não existe

```
(árvore vazia)
```

Pré-ordem: `(vazia)`

Validação estrutural: OK

Esperado: `(vazia)` → ✅ confere

---

## T02 – Duplicata e remoção inexistente

### Construção

**inserir 20**

```
20 [0]
```

Pré-ordem: `20(0)`

Validação estrutural: OK

**inserir 10**

```
        20 [1]
10 [0]
```

Pré-ordem: `20(1) 10(0)`

Validação estrutural: OK

**inserir 30**

```
        20 [0]
10 [0]          30 [0]
```

Pré-ordem: `20(0) 10(0) 30(0)`

Validação estrutural: OK

### Ações

**inserir 20**

```
        20 [0]
10 [0]          30 [0]
```

Pré-ordem: `20(0) 10(0) 30(0)`

Validação estrutural: OK

Esperado: `20(0) 10(0) 30(0)` → ✅ confere

**remover 99**

Retorno: não existe

```
        20 [0]
10 [0]          30 [0]
```

Pré-ordem: `20(0) 10(0) 30(0)`

Validação estrutural: OK

Esperado: `20(0) 10(0) 30(0)` → ✅ confere

---

## T03 – Busca (árvore final do T10)

### Construção

**inserir 50**

```
50 [0]
```

Pré-ordem: `50(0)`

Validação estrutural: OK

**inserir 20**

```
        50 [1]
20 [0]
```

Pré-ordem: `50(1) 20(0)`

Validação estrutural: OK

**inserir 80**

```
        50 [0]
20 [0]          80 [0]
```

Pré-ordem: `50(0) 20(0) 80(0)`

Validação estrutural: OK

**inserir 70**

```
         50 [-1]
20 [0]                     80 [1]
                  70 [0]
```

Pré-ordem: `50(-1) 20(0) 80(1) 70(0)`

Validação estrutural: OK

**inserir 90**

```
         50 [-1]
20 [0]                     80 [0]
                  70 [0]            90 [0]
```

Pré-ordem: `50(-1) 20(0) 80(0) 70(0) 90(0)`

Validação estrutural: OK

**inserir 60**

```
                           70 [0]
         50 [0]                     80 [-1]
20 [0]            60 [0]                     90 [0]
```

Pré-ordem: `70(0) 50(0) 20(0) 60(0) 80(-1) 90(0)`

Validação estrutural: OK

### Ações

**buscar 70**

Retorno: encontrado

```
                           70 [0]
         50 [0]                     80 [-1]
20 [0]            60 [0]                     90 [0]
```

Pré-ordem: `70(0) 50(0) 20(0) 60(0) 80(-1) 90(0)`

Validação estrutural: OK

Esperado: `encontrado` → ✅ confere

**buscar 50**

Retorno: encontrado

```
                           70 [0]
         50 [0]                     80 [-1]
20 [0]            60 [0]                     90 [0]
```

Pré-ordem: `70(0) 50(0) 20(0) 60(0) 80(-1) 90(0)`

Validação estrutural: OK

Esperado: `encontrado` → ✅ confere

**buscar 80**

Retorno: encontrado

```
                           70 [0]
         50 [0]                     80 [-1]
20 [0]            60 [0]                     90 [0]
```

Pré-ordem: `70(0) 50(0) 20(0) 60(0) 80(-1) 90(0)`

Validação estrutural: OK

Esperado: `encontrado` → ✅ confere

**buscar 20**

Retorno: encontrado

```
                           70 [0]
         50 [0]                     80 [-1]
20 [0]            60 [0]                     90 [0]
```

Pré-ordem: `70(0) 50(0) 20(0) 60(0) 80(-1) 90(0)`

Validação estrutural: OK

Esperado: `encontrado` → ✅ confere

**buscar 60**

Retorno: encontrado

```
                           70 [0]
         50 [0]                     80 [-1]
20 [0]            60 [0]                     90 [0]
```

Pré-ordem: `70(0) 50(0) 20(0) 60(0) 80(-1) 90(0)`

Validação estrutural: OK

Esperado: `encontrado` → ✅ confere

**buscar 90**

Retorno: encontrado

```
                           70 [0]
         50 [0]                     80 [-1]
20 [0]            60 [0]                     90 [0]
```

Pré-ordem: `70(0) 50(0) 20(0) 60(0) 80(-1) 90(0)`

Validação estrutural: OK

Esperado: `encontrado` → ✅ confere

**buscar 5**

Retorno: não encontrado

```
                           70 [0]
         50 [0]                     80 [-1]
20 [0]            60 [0]                     90 [0]
```

Pré-ordem: `70(0) 50(0) 20(0) 60(0) 80(-1) 90(0)`

Validação estrutural: OK

Esperado: `não encontrado` → ✅ confere

**buscar 95**

Retorno: não encontrado

```
                           70 [0]
         50 [0]                     80 [-1]
20 [0]            60 [0]                     90 [0]
```

Pré-ordem: `70(0) 50(0) 20(0) 60(0) 80(-1) 90(0)`

Validação estrutural: OK

Esperado: `não encontrado` → ✅ confere

**buscar 55**

Retorno: não encontrado

```
                           70 [0]
         50 [0]                     80 [-1]
20 [0]            60 [0]                     90 [0]
```

Pré-ordem: `70(0) 50(0) 20(0) 60(0) 80(-1) 90(0)`

Validação estrutural: OK

Esperado: `não encontrado` → ✅ confere

---

## T04 – RES em 10

### Construção

**inserir 10**

```
10 [0]
```

Pré-ordem: `10(0)`

Validação estrutural: OK

**inserir 20**

```
10 [-1]
         20 [0]
```

Pré-ordem: `10(-1) 20(0)`

Validação estrutural: OK

### Ações

**inserir 30**

```
        20 [0]
10 [0]          30 [0]
```

Pré-ordem: `20(0) 10(0) 30(0)`

Validação estrutural: OK

Esperado: `20(0) 10(0) 30(0)` → ✅ confere

---

## T05 – RSD em 30

### Construção

**inserir 30**

```
30 [0]
```

Pré-ordem: `30(0)`

Validação estrutural: OK

**inserir 20**

```
        30 [1]
20 [0]
```

Pré-ordem: `30(1) 20(0)`

Validação estrutural: OK

### Ações

**inserir 10**

```
        20 [0]
10 [0]          30 [0]
```

Pré-ordem: `20(0) 10(0) 30(0)`

Validação estrutural: OK

Esperado: `20(0) 10(0) 30(0)` → ✅ confere

---

## T06 – RDE em 10

### Construção

**inserir 10**

```
10 [0]
```

Pré-ordem: `10(0)`

Validação estrutural: OK

**inserir 30**

```
10 [-1]
         30 [0]
```

Pré-ordem: `10(-1) 30(0)`

Validação estrutural: OK

### Ações

**inserir 20**

```
        20 [0]
10 [0]          30 [0]
```

Pré-ordem: `20(0) 10(0) 30(0)`

Validação estrutural: OK

Esperado: `20(0) 10(0) 30(0)` → ✅ confere

---

## T07 – RDD em 30

### Construção

**inserir 30**

```
30 [0]
```

Pré-ordem: `30(0)`

Validação estrutural: OK

**inserir 10**

```
        30 [1]
10 [0]
```

Pré-ordem: `30(1) 10(0)`

Validação estrutural: OK

### Ações

**inserir 20**

```
        20 [0]
10 [0]          30 [0]
```

Pré-ordem: `20(0) 10(0) 30(0)`

Validação estrutural: OK

Esperado: `20(0) 10(0) 30(0)` → ✅ confere

---

## T08 – RES com subárvore movida

### Construção

**inserir 32**

```
32 [0]
```

Pré-ordem: `32(0)`

Validação estrutural: OK

**inserir 31**

```
        32 [1]
31 [0]
```

Pré-ordem: `32(1) 31(0)`

Validação estrutural: OK

**inserir 35**

```
        32 [0]
31 [0]          35 [0]
```

Pré-ordem: `32(0) 31(0) 35(0)`

Validação estrutural: OK

**inserir 33**

```
         32 [-1]
31 [0]                     35 [1]
                  33 [0]
```

Pré-ordem: `32(-1) 31(0) 35(1) 33(0)`

Validação estrutural: OK

**inserir 36**

```
         32 [-1]
31 [0]                     35 [0]
                  33 [0]            36 [0]
```

Pré-ordem: `32(-1) 31(0) 35(0) 33(0) 36(0)`

Validação estrutural: OK

### Ações

**inserir 38**

```
                           35 [0]
         32 [0]                     36 [-1]
31 [0]            33 [0]                     38 [0]
```

Pré-ordem: `35(0) 32(0) 31(0) 33(0) 36(-1) 38(0)`

Validação estrutural: OK

Esperado: `35(0) 32(0) 31(0) 33(0) 36(-1) 38(0)` → ✅ confere

---

## T09 – RSD com subárvore movida

### Construção

**inserir 50**

```
50 [0]
```

Pré-ordem: `50(0)`

Validação estrutural: OK

**inserir 30**

```
        50 [1]
30 [0]
```

Pré-ordem: `50(1) 30(0)`

Validação estrutural: OK

**inserir 70**

```
        50 [0]
30 [0]          70 [0]
```

Pré-ordem: `50(0) 30(0) 70(0)`

Validação estrutural: OK

**inserir 20**

```
                50 [1]
        30 [1]          70 [0]
20 [0]
```

Pré-ordem: `50(1) 30(1) 20(0) 70(0)`

Validação estrutural: OK

**inserir 40**

```
                        50 [1]
        30 [0]                  70 [0]
20 [0]          40 [0]
```

Pré-ordem: `50(1) 30(0) 20(0) 40(0) 70(0)`

Validação estrutural: OK

### Ações

**inserir 10**

```
                30 [0]
        20 [1]                  50 [0]
10 [0]                  40 [0]          70 [0]
```

Pré-ordem: `30(0) 20(1) 10(0) 50(0) 40(0) 70(0)`

Validação estrutural: OK

Esperado: `30(0) 20(1) 10(0) 50(0) 40(0) 70(0)` → ✅ confere

---

## T10 – RDE, neto termina com +1

### Construção

**inserir 50**

```
50 [0]
```

Pré-ordem: `50(0)`

Validação estrutural: OK

**inserir 20**

```
        50 [1]
20 [0]
```

Pré-ordem: `50(1) 20(0)`

Validação estrutural: OK

**inserir 80**

```
        50 [0]
20 [0]          80 [0]
```

Pré-ordem: `50(0) 20(0) 80(0)`

Validação estrutural: OK

**inserir 70**

```
         50 [-1]
20 [0]                     80 [1]
                  70 [0]
```

Pré-ordem: `50(-1) 20(0) 80(1) 70(0)`

Validação estrutural: OK

**inserir 90**

```
         50 [-1]
20 [0]                     80 [0]
                  70 [0]            90 [0]
```

Pré-ordem: `50(-1) 20(0) 80(0) 70(0) 90(0)`

Validação estrutural: OK

### Ações

**inserir 60**

```
                           70 [0]
         50 [0]                     80 [-1]
20 [0]            60 [0]                     90 [0]
```

Pré-ordem: `70(0) 50(0) 20(0) 60(0) 80(-1) 90(0)`

Validação estrutural: OK

Esperado: `70(0) 50(0) 20(0) 60(0) 80(-1) 90(0)` → ✅ confere

---

## T11 – RDE, neto termina com −1

### Construção

**inserir 50**

```
50 [0]
```

Pré-ordem: `50(0)`

Validação estrutural: OK

**inserir 20**

```
        50 [1]
20 [0]
```

Pré-ordem: `50(1) 20(0)`

Validação estrutural: OK

**inserir 80**

```
        50 [0]
20 [0]          80 [0]
```

Pré-ordem: `50(0) 20(0) 80(0)`

Validação estrutural: OK

**inserir 70**

```
         50 [-1]
20 [0]                     80 [1]
                  70 [0]
```

Pré-ordem: `50(-1) 20(0) 80(1) 70(0)`

Validação estrutural: OK

**inserir 90**

```
         50 [-1]
20 [0]                     80 [0]
                  70 [0]            90 [0]
```

Pré-ordem: `50(-1) 20(0) 80(0) 70(0) 90(0)`

Validação estrutural: OK

### Ações

**inserir 75**

```
                70 [0]
        50 [1]                  80 [0]
20 [0]                  75 [0]          90 [0]
```

Pré-ordem: `70(0) 50(1) 20(0) 80(0) 75(0) 90(0)`

Validação estrutural: OK

Esperado: `70(0) 50(1) 20(0) 80(0) 75(0) 90(0)` → ✅ confere

---

## T12 – RDD, neto termina com +1

### Construção

**inserir 50**

```
50 [0]
```

Pré-ordem: `50(0)`

Validação estrutural: OK

**inserir 20**

```
        50 [1]
20 [0]
```

Pré-ordem: `50(1) 20(0)`

Validação estrutural: OK

**inserir 80**

```
        50 [0]
20 [0]          80 [0]
```

Pré-ordem: `50(0) 20(0) 80(0)`

Validação estrutural: OK

**inserir 10**

```
                50 [1]
        20 [1]          80 [0]
10 [0]
```

Pré-ordem: `50(1) 20(1) 10(0) 80(0)`

Validação estrutural: OK

**inserir 30**

```
                        50 [1]
        20 [0]                  80 [0]
10 [0]          30 [0]
```

Pré-ordem: `50(1) 20(0) 10(0) 30(0) 80(0)`

Validação estrutural: OK

### Ações

**inserir 25**

```
                           30 [0]
         20 [0]                     50 [-1]
10 [0]            25 [0]                     80 [0]
```

Pré-ordem: `30(0) 20(0) 10(0) 25(0) 50(-1) 80(0)`

Validação estrutural: OK

Esperado: `30(0) 20(0) 10(0) 25(0) 50(-1) 80(0)` → ✅ confere

---

## T13 – RDD, neto termina com −1

### Construção

**inserir 50**

```
50 [0]
```

Pré-ordem: `50(0)`

Validação estrutural: OK

**inserir 20**

```
        50 [1]
20 [0]
```

Pré-ordem: `50(1) 20(0)`

Validação estrutural: OK

**inserir 80**

```
        50 [0]
20 [0]          80 [0]
```

Pré-ordem: `50(0) 20(0) 80(0)`

Validação estrutural: OK

**inserir 10**

```
                50 [1]
        20 [1]          80 [0]
10 [0]
```

Pré-ordem: `50(1) 20(1) 10(0) 80(0)`

Validação estrutural: OK

**inserir 30**

```
                        50 [1]
        20 [0]                  80 [0]
10 [0]          30 [0]
```

Pré-ordem: `50(1) 20(0) 10(0) 30(0) 80(0)`

Validação estrutural: OK

### Ações

**inserir 35**

```
                30 [0]
        20 [1]                  50 [0]
10 [0]                  35 [0]          80 [0]
```

Pré-ordem: `30(0) 20(1) 10(0) 50(0) 35(0) 80(0)`

Validação estrutural: OK

Esperado: `30(0) 20(1) 10(0) 50(0) 35(0) 80(0)` → ✅ confere

---

## T14 – Parada da propagação

### Construção

**inserir 20**

```
20 [0]
```

Pré-ordem: `20(0)`

Validação estrutural: OK

**inserir 10**

```
        20 [1]
10 [0]
```

Pré-ordem: `20(1) 10(0)`

Validação estrutural: OK

**inserir 30**

```
        20 [0]
10 [0]          30 [0]
```

Pré-ordem: `20(0) 10(0) 30(0)`

Validação estrutural: OK

**inserir 5**

```
                20 [1]
        10 [1]          30 [0]
5 [0]
```

Pré-ordem: `20(1) 10(1) 5(0) 30(0)`

Validação estrutural: OK

### Ações

**inserir 15**

```
                        20 [1]
        10 [0]                  30 [0]
5 [0]           15 [0]
```

Pré-ordem: `20(1) 10(0) 5(0) 15(0) 30(0)`

Validação estrutural: OK

Esperado: `20(1) 10(0) 5(0) 15(0) 30(0)` → ✅ confere

---

## T15 – Rotação fora da raiz

### Construção

**inserir 50**

```
50 [0]
```

Pré-ordem: `50(0)`

Validação estrutural: OK

**inserir 30**

```
        50 [1]
30 [0]
```

Pré-ordem: `50(1) 30(0)`

Validação estrutural: OK

**inserir 70**

```
        50 [0]
30 [0]          70 [0]
```

Pré-ordem: `50(0) 30(0) 70(0)`

Validação estrutural: OK

**inserir 20**

```
                50 [1]
        30 [1]          70 [0]
20 [0]
```

Pré-ordem: `50(1) 30(1) 20(0) 70(0)`

Validação estrutural: OK

**inserir 40**

```
                        50 [1]
        30 [0]                  70 [0]
20 [0]          40 [0]
```

Pré-ordem: `50(1) 30(0) 20(0) 40(0) 70(0)`

Validação estrutural: OK

**inserir 60**

```
                        50 [0]
        30 [0]                          70 [1]
20 [0]          40 [0]          60 [0]
```

Pré-ordem: `50(0) 30(0) 20(0) 40(0) 70(1) 60(0)`

Validação estrutural: OK

**inserir 80**

```
                        50 [0]
        30 [0]                          70 [0]
20 [0]          40 [0]          60 [0]          80 [0]
```

Pré-ordem: `50(0) 30(0) 20(0) 40(0) 70(0) 60(0) 80(0)`

Validação estrutural: OK

### Ações

**inserir 90**

```
                           50 [-1]
         30 [0]                              70 [-1]
20 [0]            40 [0]            60 [0]            80 [-1]
                                                               90 [0]
```

Pré-ordem: `50(-1) 30(0) 20(0) 40(0) 70(-1) 60(0) 80(-1) 90(0)`

Validação estrutural: OK

**inserir 100**

```
                           50 [-1]
         30 [0]                              70 [-1]
20 [0]            40 [0]            60 [0]                     90 [0]
                                                      80 [0]            100 [0]
```

Pré-ordem: `50(-1) 30(0) 20(0) 40(0) 70(-1) 60(0) 90(0) 80(0) 100(0)`

Validação estrutural: OK

Esperado: `50(-1) 30(0) 20(0) 40(0) 70(-1) 60(0) 90(0) 80(0) 100(0)` → ✅ confere

---

## T16 – Sequência do slide

### Construção

**inserir 10**

```
10 [0]
```

Pré-ordem: `10(0)`

Validação estrutural: OK

**inserir 20**

```
10 [-1]
         20 [0]
```

Pré-ordem: `10(-1) 20(0)`

Validação estrutural: OK

**inserir 30**

```
        20 [0]
10 [0]          30 [0]
```

Pré-ordem: `20(0) 10(0) 30(0)`

Validação estrutural: OK

**inserir 40**

```
         20 [-1]
10 [0]            30 [-1]
                           40 [0]
```

Pré-ordem: `20(-1) 10(0) 30(-1) 40(0)`

Validação estrutural: OK

**inserir 50**

```
         20 [-1]
10 [0]                     40 [0]
                  30 [0]            50 [0]
```

Pré-ordem: `20(-1) 10(0) 40(0) 30(0) 50(0)`

Validação estrutural: OK

**inserir 25**

```
                           30 [0]
         20 [0]                     40 [-1]
10 [0]            25 [0]                     50 [0]
```

Pré-ordem: `30(0) 20(0) 10(0) 25(0) 40(-1) 50(0)`

Validação estrutural: OK

**inserir 60**

```
                        30 [0]
        20 [0]                          50 [0]
10 [0]          25 [0]          40 [0]          60 [0]
```

Pré-ordem: `30(0) 20(0) 10(0) 25(0) 50(0) 40(0) 60(0)`

Validação estrutural: OK

**inserir 70**

```
                           30 [-1]
         20 [0]                              50 [-1]
10 [0]            25 [0]            40 [0]            60 [-1]
                                                               70 [0]
```

Pré-ordem: `30(-1) 20(0) 10(0) 25(0) 50(-1) 40(0) 60(-1) 70(0)`

Validação estrutural: OK

**inserir 80**

```
                           30 [-1]
         20 [0]                              50 [-1]
10 [0]            25 [0]            40 [0]                     70 [0]
                                                      60 [0]            80 [0]
```

Pré-ordem: `30(-1) 20(0) 10(0) 25(0) 50(-1) 40(0) 70(0) 60(0) 80(0)`

Validação estrutural: OK

### Ações

**inserir 90**

```
                           30 [-1]
         20 [0]                                                70 [0]
10 [0]            25 [0]                     50 [0]                     80 [-1]
                                    40 [0]            60 [0]                     90 [0]
```

Pré-ordem: `30(-1) 20(0) 10(0) 25(0) 70(0) 50(0) 40(0) 60(0) 80(-1) 90(0)`

Validação estrutural: OK

Esperado: `30(-1) 20(0) 10(0) 25(0) 70(0) 50(0) 40(0) 60(0) 80(-1) 90(0)` → ✅ confere

---

## R01 – Folha, sem rotação

### Construção

**inserir 20**

```
20 [0]
```

Pré-ordem: `20(0)`

Validação estrutural: OK

**inserir 10**

```
        20 [1]
10 [0]
```

Pré-ordem: `20(1) 10(0)`

Validação estrutural: OK

**inserir 30**

```
        20 [0]
10 [0]          30 [0]
```

Pré-ordem: `20(0) 10(0) 30(0)`

Validação estrutural: OK

### Ações

**remover 10**

Retorno: removido

```
20 [-1]
         30 [0]
```

Pré-ordem: `20(-1) 30(0)`

Validação estrutural: OK

Esperado: `20(-1) 30(0)` → ✅ confere

---

## R02 – Folha → RES

### Construção

**inserir 20**

```
20 [0]
```

Pré-ordem: `20(0)`

Validação estrutural: OK

**inserir 10**

```
        20 [1]
10 [0]
```

Pré-ordem: `20(1) 10(0)`

Validação estrutural: OK

**inserir 30**

```
        20 [0]
10 [0]          30 [0]
```

Pré-ordem: `20(0) 10(0) 30(0)`

Validação estrutural: OK

**inserir 40**

```
         20 [-1]
10 [0]            30 [-1]
                           40 [0]
```

Pré-ordem: `20(-1) 10(0) 30(-1) 40(0)`

Validação estrutural: OK

### Ações

**remover 10**

Retorno: removido

```
        30 [0]
20 [0]          40 [0]
```

Pré-ordem: `30(0) 20(0) 40(0)`

Validação estrutural: OK

Esperado: `30(0) 20(0) 40(0)` → ✅ confere

---

## R03 – Folha → RSD

### Construção

**inserir 20**

```
20 [0]
```

Pré-ordem: `20(0)`

Validação estrutural: OK

**inserir 10**

```
        20 [1]
10 [0]
```

Pré-ordem: `20(1) 10(0)`

Validação estrutural: OK

**inserir 30**

```
        20 [0]
10 [0]          30 [0]
```

Pré-ordem: `20(0) 10(0) 30(0)`

Validação estrutural: OK

**inserir 5**

```
                20 [1]
        10 [1]          30 [0]
5 [0]
```

Pré-ordem: `20(1) 10(1) 5(0) 30(0)`

Validação estrutural: OK

### Ações

**remover 30**

Retorno: removido

```
        10 [0]
5 [0]           20 [0]
```

Pré-ordem: `10(0) 5(0) 20(0)`

Validação estrutural: OK

Esperado: `10(0) 5(0) 20(0)` → ✅ confere

---

## R04 – Folha → RDE

### Construção

**inserir 20**

```
20 [0]
```

Pré-ordem: `20(0)`

Validação estrutural: OK

**inserir 10**

```
        20 [1]
10 [0]
```

Pré-ordem: `20(1) 10(0)`

Validação estrutural: OK

**inserir 30**

```
        20 [0]
10 [0]          30 [0]
```

Pré-ordem: `20(0) 10(0) 30(0)`

Validação estrutural: OK

**inserir 25**

```
         20 [-1]
10 [0]                     30 [1]
                  25 [0]
```

Pré-ordem: `20(-1) 10(0) 30(1) 25(0)`

Validação estrutural: OK

### Ações

**remover 10**

Retorno: removido

```
        25 [0]
20 [0]          30 [0]
```

Pré-ordem: `25(0) 20(0) 30(0)`

Validação estrutural: OK

Esperado: `25(0) 20(0) 30(0)` → ✅ confere

---

## R05 – Folha → RDD

### Construção

**inserir 20**

```
20 [0]
```

Pré-ordem: `20(0)`

Validação estrutural: OK

**inserir 10**

```
        20 [1]
10 [0]
```

Pré-ordem: `20(1) 10(0)`

Validação estrutural: OK

**inserir 30**

```
        20 [0]
10 [0]          30 [0]
```

Pré-ordem: `20(0) 10(0) 30(0)`

Validação estrutural: OK

**inserir 15**

```
                  20 [1]
10 [-1]                    30 [0]
         15 [0]
```

Pré-ordem: `20(1) 10(-1) 15(0) 30(0)`

Validação estrutural: OK

### Ações

**remover 30**

Retorno: removido

```
        15 [0]
10 [0]          20 [0]
```

Pré-ordem: `15(0) 10(0) 20(0)`

Validação estrutural: OK

Esperado: `15(0) 10(0) 20(0)` → ✅ confere

---

## R06 – Nó com 1 filho

### Construção

**inserir 20**

```
20 [0]
```

Pré-ordem: `20(0)`

Validação estrutural: OK

**inserir 10**

```
        20 [1]
10 [0]
```

Pré-ordem: `20(1) 10(0)`

Validação estrutural: OK

**inserir 30**

```
        20 [0]
10 [0]          30 [0]
```

Pré-ordem: `20(0) 10(0) 30(0)`

Validação estrutural: OK

**inserir 40**

```
         20 [-1]
10 [0]            30 [-1]
                           40 [0]
```

Pré-ordem: `20(-1) 10(0) 30(-1) 40(0)`

Validação estrutural: OK

### Ações

**remover 30**

Retorno: removido

```
        20 [0]
10 [0]          40 [0]
```

Pré-ordem: `20(0) 10(0) 40(0)`

Validação estrutural: OK

Esperado: `20(0) 10(0) 40(0)` → ✅ confere

---

## R07 – RES com filho de FB = 0

### Construção

**inserir 20**

```
20 [0]
```

Pré-ordem: `20(0)`

Validação estrutural: OK

**inserir 10**

```
        20 [1]
10 [0]
```

Pré-ordem: `20(1) 10(0)`

Validação estrutural: OK

**inserir 30**

```
        20 [0]
10 [0]          30 [0]
```

Pré-ordem: `20(0) 10(0) 30(0)`

Validação estrutural: OK

**inserir 25**

```
         20 [-1]
10 [0]                     30 [1]
                  25 [0]
```

Pré-ordem: `20(-1) 10(0) 30(1) 25(0)`

Validação estrutural: OK

**inserir 35**

```
         20 [-1]
10 [0]                     30 [0]
                  25 [0]            35 [0]
```

Pré-ordem: `20(-1) 10(0) 30(0) 25(0) 35(0)`

Validação estrutural: OK

### Ações

**remover 10**

Retorno: removido

```
                  30 [1]
20 [-1]                    35 [0]
         25 [0]
```

Pré-ordem: `30(1) 20(-1) 25(0) 35(0)`

Validação estrutural: OK

Esperado: `30(1) 20(-1) 25(0) 35(0)` → ✅ confere

---

## R08 – RSD com filho de FB = 0

### Construção

**inserir 20**

```
20 [0]
```

Pré-ordem: `20(0)`

Validação estrutural: OK

**inserir 10**

```
        20 [1]
10 [0]
```

Pré-ordem: `20(1) 10(0)`

Validação estrutural: OK

**inserir 30**

```
        20 [0]
10 [0]          30 [0]
```

Pré-ordem: `20(0) 10(0) 30(0)`

Validação estrutural: OK

**inserir 5**

```
                20 [1]
        10 [1]          30 [0]
5 [0]
```

Pré-ordem: `20(1) 10(1) 5(0) 30(0)`

Validação estrutural: OK

**inserir 15**

```
                        20 [1]
        10 [0]                  30 [0]
5 [0]           15 [0]
```

Pré-ordem: `20(1) 10(0) 5(0) 15(0) 30(0)`

Validação estrutural: OK

### Ações

**remover 30**

Retorno: removido

```
         10 [-1]
5 [0]                      20 [1]
                  15 [0]
```

Pré-ordem: `10(-1) 5(0) 20(1) 15(0)`

Validação estrutural: OK

Esperado: `10(-1) 5(0) 20(1) 15(0)` → ✅ confere

---

## R09 – Duas rotações numa única remoção (cascata)

### Construção

**inserir 50**

```
50 [0]
```

Pré-ordem: `50(0)`

Validação estrutural: OK

**inserir 30**

```
        50 [1]
30 [0]
```

Pré-ordem: `50(1) 30(0)`

Validação estrutural: OK

**inserir 70**

```
        50 [0]
30 [0]          70 [0]
```

Pré-ordem: `50(0) 30(0) 70(0)`

Validação estrutural: OK

**inserir 20**

```
                50 [1]
        30 [1]          70 [0]
20 [0]
```

Pré-ordem: `50(1) 30(1) 20(0) 70(0)`

Validação estrutural: OK

**inserir 40**

```
                        50 [1]
        30 [0]                  70 [0]
20 [0]          40 [0]
```

Pré-ordem: `50(1) 30(0) 20(0) 40(0) 70(0)`

Validação estrutural: OK

**inserir 60**

```
                        50 [0]
        30 [0]                          70 [1]
20 [0]          40 [0]          60 [0]
```

Pré-ordem: `50(0) 30(0) 20(0) 40(0) 70(1) 60(0)`

Validação estrutural: OK

**inserir 80**

```
                        50 [0]
        30 [0]                          70 [0]
20 [0]          40 [0]          60 [0]          80 [0]
```

Pré-ordem: `50(0) 30(0) 20(0) 40(0) 70(0) 60(0) 80(0)`

Validação estrutural: OK

**inserir 10**

```
                                50 [1]
                30 [1]                          70 [0]
        20 [1]          40 [0]          60 [0]          80 [0]
10 [0]
```

Pré-ordem: `50(1) 30(1) 20(1) 10(0) 40(0) 70(0) 60(0) 80(0)`

Validação estrutural: OK

**inserir 35**

```
                                        50 [1]
                30 [0]                                  70 [0]
        20 [1]                  40 [1]          60 [0]          80 [0]
10 [0]                  35 [0]
```

Pré-ordem: `50(1) 30(0) 20(1) 10(0) 40(1) 35(0) 70(0) 60(0) 80(0)`

Validação estrutural: OK

**inserir 45**

```
                                                50 [1]
                30 [0]                                          70 [0]
        20 [1]                  40 [0]                  60 [0]          80 [0]
10 [0]                  35 [0]          45 [0]
```

Pré-ordem: `50(1) 30(0) 20(1) 10(0) 40(0) 35(0) 45(0) 70(0) 60(0) 80(0)`

Validação estrutural: OK

**inserir 90**

```
                                                      50 [0]
                  30 [0]                                                70 [-1]
         20 [1]                     40 [0]                     60 [0]            80 [-1]
10 [0]                     35 [0]            45 [0]                                       90 [0]
```

Pré-ordem: `50(0) 30(0) 20(1) 10(0) 40(0) 35(0) 45(0) 70(-1) 60(0) 80(-1) 90(0)`

Validação estrutural: OK

**inserir 47**

```
                                                               50 [1]
                  30 [-1]                                                        70 [-1]
         20 [1]                     40 [-1]                             60 [0]            80 [-1]
10 [0]                     35 [0]            45 [-1]                                               90 [0]
                                                      47 [0]
```

Pré-ordem: `50(1) 30(-1) 20(1) 10(0) 40(-1) 35(0) 45(-1) 47(0) 70(-1) 60(0) 80(-1) 90(0)`

Validação estrutural: OK

### Ações

**remover 60**

Retorno: removido

```
                                    40 [0]
                  30 [1]                                       50 [0]
         20 [1]            35 [0]            45 [-1]                             80 [0]
10 [0]                                                47 [0]            70 [0]            90 [0]
```

Pré-ordem: `40(0) 30(1) 20(1) 10(0) 35(0) 50(0) 45(-1) 47(0) 80(0) 70(0) 90(0)`

Validação estrutural: OK

Esperado: `40(0) 30(1) 20(1) 10(0) 35(0) 50(0) 45(-1) 47(0) 80(0) 70(0) 90(0)` → ✅ confere

---

## R10 – Remover nó interno com 2 filhos

### Construção

**inserir 50**

```
50 [0]
```

Pré-ordem: `50(0)`

Validação estrutural: OK

**inserir 30**

```
        50 [1]
30 [0]
```

Pré-ordem: `50(1) 30(0)`

Validação estrutural: OK

**inserir 70**

```
        50 [0]
30 [0]          70 [0]
```

Pré-ordem: `50(0) 30(0) 70(0)`

Validação estrutural: OK

**inserir 20**

```
                50 [1]
        30 [1]          70 [0]
20 [0]
```

Pré-ordem: `50(1) 30(1) 20(0) 70(0)`

Validação estrutural: OK

**inserir 40**

```
                        50 [1]
        30 [0]                  70 [0]
20 [0]          40 [0]
```

Pré-ordem: `50(1) 30(0) 20(0) 40(0) 70(0)`

Validação estrutural: OK

**inserir 60**

```
                        50 [0]
        30 [0]                          70 [1]
20 [0]          40 [0]          60 [0]
```

Pré-ordem: `50(0) 30(0) 20(0) 40(0) 70(1) 60(0)`

Validação estrutural: OK

**inserir 80**

```
                        50 [0]
        30 [0]                          70 [0]
20 [0]          40 [0]          60 [0]          80 [0]
```

Pré-ordem: `50(0) 30(0) 20(0) 40(0) 70(0) 60(0) 80(0)`

Validação estrutural: OK

### Ações

**remover 30**

Retorno: removido

```
                50 [0]
        40 [1]                  70 [0]
20 [0]                  60 [0]          80 [0]
```

Pré-ordem: `50(0) 40(1) 20(0) 70(0) 60(0) 80(0)`

Validação estrutural: OK

Esperado: `50(0) 40(1) 20(0) 70(0) 60(0) 80(0)` → ✅ confere

---

## R11 – Remover raiz com 2 filhos

### Construção

**inserir 50**

```
50 [0]
```

Pré-ordem: `50(0)`

Validação estrutural: OK

**inserir 30**

```
        50 [1]
30 [0]
```

Pré-ordem: `50(1) 30(0)`

Validação estrutural: OK

**inserir 70**

```
        50 [0]
30 [0]          70 [0]
```

Pré-ordem: `50(0) 30(0) 70(0)`

Validação estrutural: OK

**inserir 20**

```
                50 [1]
        30 [1]          70 [0]
20 [0]
```

Pré-ordem: `50(1) 30(1) 20(0) 70(0)`

Validação estrutural: OK

**inserir 40**

```
                        50 [1]
        30 [0]                  70 [0]
20 [0]          40 [0]
```

Pré-ordem: `50(1) 30(0) 20(0) 40(0) 70(0)`

Validação estrutural: OK

**inserir 60**

```
                        50 [0]
        30 [0]                          70 [1]
20 [0]          40 [0]          60 [0]
```

Pré-ordem: `50(0) 30(0) 20(0) 40(0) 70(1) 60(0)`

Validação estrutural: OK

**inserir 80**

```
                        50 [0]
        30 [0]                          70 [0]
20 [0]          40 [0]          60 [0]          80 [0]
```

Pré-ordem: `50(0) 30(0) 20(0) 40(0) 70(0) 60(0) 80(0)`

Validação estrutural: OK

### Ações

**remover 50**

Retorno: removido

```
                           60 [0]
         30 [0]                     70 [-1]
20 [0]            40 [0]                     80 [0]
```

Pré-ordem: `60(0) 30(0) 20(0) 40(0) 70(-1) 80(0)`

Validação estrutural: OK

Esperado: `60(0) 30(0) 20(0) 40(0) 70(-1) 80(0)` → ✅ confere

---

## R12 – Remoção de 2 filhos que gera rotação

### Construção

**inserir 20**

```
20 [0]
```

Pré-ordem: `20(0)`

Validação estrutural: OK

**inserir 10**

```
        20 [1]
10 [0]
```

Pré-ordem: `20(1) 10(0)`

Validação estrutural: OK

**inserir 30**

```
        20 [0]
10 [0]          30 [0]
```

Pré-ordem: `20(0) 10(0) 30(0)`

Validação estrutural: OK

**inserir 5**

```
                20 [1]
        10 [1]          30 [0]
5 [0]
```

Pré-ordem: `20(1) 10(1) 5(0) 30(0)`

Validação estrutural: OK

**inserir 15**

```
                        20 [1]
        10 [0]                  30 [0]
5 [0]           15 [0]
```

Pré-ordem: `20(1) 10(0) 5(0) 15(0) 30(0)`

Validação estrutural: OK

### Ações

**remover 20**

Retorno: removido

```
         10 [-1]
5 [0]                      30 [1]
                  15 [0]
```

Pré-ordem: `10(-1) 5(0) 30(1) 15(0)`

Validação estrutural: OK

Esperado: `10(-1) 5(0) 30(1) 15(0)` → ✅ confere

---

## B09 – Sequência longa de remoção (Ex2 do slide)

### Construção

**inserir 30**

```
30 [0]
```

Pré-ordem: `30(0)`

Validação estrutural: OK

**inserir 20**

```
        30 [1]
20 [0]
```

Pré-ordem: `30(1) 20(0)`

Validação estrutural: OK

**inserir 50**

```
        30 [0]
20 [0]          50 [0]
```

Pré-ordem: `30(0) 20(0) 50(0)`

Validação estrutural: OK

**inserir 10**

```
                30 [1]
        20 [1]          50 [0]
10 [0]
```

Pré-ordem: `30(1) 20(1) 10(0) 50(0)`

Validação estrutural: OK

**inserir 25**

```
                        30 [1]
        20 [0]                  50 [0]
10 [0]          25 [0]
```

Pré-ordem: `30(1) 20(0) 10(0) 25(0) 50(0)`

Validação estrutural: OK

**inserir 40**

```
                        30 [0]
        20 [0]                          50 [1]
10 [0]          25 [0]          40 [0]
```

Pré-ordem: `30(0) 20(0) 10(0) 25(0) 50(1) 40(0)`

Validação estrutural: OK

**inserir 70**

```
                        30 [0]
        20 [0]                          50 [0]
10 [0]          25 [0]          40 [0]          70 [0]
```

Pré-ordem: `30(0) 20(0) 10(0) 25(0) 50(0) 40(0) 70(0)`

Validação estrutural: OK

**inserir 35**

```
                           30 [-1]
         20 [0]                                       50 [1]
10 [0]            25 [0]                     40 [1]            70 [0]
                                    35 [0]
```

Pré-ordem: `30(-1) 20(0) 10(0) 25(0) 50(1) 40(1) 35(0) 70(0)`

Validação estrutural: OK

**inserir 60**

```
                           30 [-1]
         20 [0]                                       50 [0]
10 [0]            25 [0]                     40 [1]                     70 [1]
                                    35 [0]                     60 [0]
```

Pré-ordem: `30(-1) 20(0) 10(0) 25(0) 50(0) 40(1) 35(0) 70(1) 60(0)`

Validação estrutural: OK

**inserir 80**

```
                           30 [-1]
         20 [0]                                       50 [0]
10 [0]            25 [0]                     40 [1]                     70 [0]
                                    35 [0]                     60 [0]            80 [0]
```

Pré-ordem: `30(-1) 20(0) 10(0) 25(0) 50(0) 40(1) 35(0) 70(0) 60(0) 80(0)`

Validação estrutural: OK

### Ações

**mostrar**

```
                           30 [-1]
         20 [0]                                       50 [0]
10 [0]            25 [0]                     40 [1]                     70 [0]
                                    35 [0]                     60 [0]            80 [0]
```

Pré-ordem: `30(-1) 20(0) 10(0) 25(0) 50(0) 40(1) 35(0) 70(0) 60(0) 80(0)`

Validação estrutural: OK

Esperado: `30(-1) 20(0) 10(0) 25(0) 50(0) 40(1) 35(0) 70(0) 60(0) 80(0)` → ✅ confere

**remover 40**

Retorno: removido

```
                           30 [-1]
         20 [0]                              50 [-1]
10 [0]            25 [0]            35 [0]                     70 [0]
                                                      60 [0]            80 [0]
```

Pré-ordem: `30(-1) 20(0) 10(0) 25(0) 50(-1) 35(0) 70(0) 60(0) 80(0)`

Validação estrutural: OK

Esperado: `30(-1) 20(0) 10(0) 25(0) 50(-1) 35(0) 70(0) 60(0) 80(0)` → ✅ confere

**remover 25**

Retorno: removido

```
                  30 [-1]
         20 [1]                     50 [-1]
10 [0]                     35 [0]                     70 [0]
                                             60 [0]            80 [0]
```

Pré-ordem: `30(-1) 20(1) 10(0) 50(-1) 35(0) 70(0) 60(0) 80(0)`

Validação estrutural: OK

Esperado: `30(-1) 20(1) 10(0) 50(-1) 35(0) 70(0) 60(0) 80(0)` → ✅ confere

**remover 50**

Retorno: removido

```
                  30 [-1]
         20 [1]                     60 [-1]
10 [0]                     35 [0]            70 [-1]
                                                      80 [0]
```

Pré-ordem: `30(-1) 20(1) 10(0) 60(-1) 35(0) 70(-1) 80(0)`

Validação estrutural: OK

Esperado: `30(-1) 20(1) 10(0) 60(-1) 35(0) 70(-1) 80(0)` → ✅ confere

**remover 10**

Retorno: removido

```
                           60 [0]
         30 [0]                     70 [-1]
20 [0]            35 [0]                     80 [0]
```

Pré-ordem: `60(0) 30(0) 20(0) 35(0) 70(-1) 80(0)`

Validação estrutural: OK

Esperado: `60(0) 30(0) 20(0) 35(0) 70(-1) 80(0)` → ✅ confere

**remover 35**

Retorno: removido

```
                  60 [0]
         30 [1]            70 [-1]
20 [0]                              80 [0]
```

Pré-ordem: `60(0) 30(1) 20(0) 70(-1) 80(0)`

Validação estrutural: OK

Esperado: `60(0) 30(1) 20(0) 70(-1) 80(0)` → ✅ confere

**remover 30**

Retorno: removido

```
         60 [-1]
20 [0]            70 [-1]
                           80 [0]
```

Pré-ordem: `60(-1) 20(0) 70(-1) 80(0)`

Validação estrutural: OK

Esperado: `60(-1) 20(0) 70(-1) 80(0)` → ✅ confere

**remover 20**

Retorno: removido

```
        70 [0]
60 [0]          80 [0]
```

Pré-ordem: `70(0) 60(0) 80(0)`

Validação estrutural: OK

Esperado: `70(0) 60(0) 80(0)` → ✅ confere

**remover 70**

Retorno: removido

```
        80 [1]
60 [0]
```

Pré-ordem: `80(1) 60(0)`

Validação estrutural: OK

Esperado: `80(1) 60(0)` → ✅ confere

**remover 60**

Retorno: removido

```
80 [0]
```

Pré-ordem: `80(0)`

Validação estrutural: OK

Esperado: `80(0)` → ✅ confere

---

## S01 – Inserir de 1 a 15 em ordem crescente

### Construção

**inserir 1**

```
1 [0]
```

Pré-ordem: `1(0)`

Validação estrutural: OK

**inserir 2**

```
1 [-1]
        2 [0]
```

Pré-ordem: `1(-1) 2(0)`

Validação estrutural: OK

**inserir 3**

```
       2 [0]
1 [0]         3 [0]
```

Pré-ordem: `2(0) 1(0) 3(0)`

Validação estrutural: OK

**inserir 4**

```
        2 [-1]
1 [0]           3 [-1]
                        4 [0]
```

Pré-ordem: `2(-1) 1(0) 3(-1) 4(0)`

Validação estrutural: OK

**inserir 5**

```
        2 [-1]
1 [0]                   4 [0]
                3 [0]           5 [0]
```

Pré-ordem: `2(-1) 1(0) 4(0) 3(0) 5(0)`

Validação estrutural: OK

**inserir 6**

```
                        4 [0]
        2 [0]                   5 [-1]
1 [0]           3 [0]                   6 [0]
```

Pré-ordem: `4(0) 2(0) 1(0) 3(0) 5(-1) 6(0)`

Validação estrutural: OK

**inserir 7**

```
                     4 [0]
       2 [0]                       6 [0]
1 [0]         3 [0]         5 [0]         7 [0]
```

Pré-ordem: `4(0) 2(0) 1(0) 3(0) 6(0) 5(0) 7(0)`

Validação estrutural: OK

**inserir 8**

```
                        4 [-1]
        2 [0]                           6 [-1]
1 [0]           3 [0]           5 [0]           7 [-1]
                                                        8 [0]
```

Pré-ordem: `4(-1) 2(0) 1(0) 3(0) 6(-1) 5(0) 7(-1) 8(0)`

Validação estrutural: OK

**inserir 9**

```
                        4 [-1]
        2 [0]                           6 [-1]
1 [0]           3 [0]           5 [0]                   8 [0]
                                                7 [0]           9 [0]
```

Pré-ordem: `4(-1) 2(0) 1(0) 3(0) 6(-1) 5(0) 8(0) 7(0) 9(0)`

Validação estrutural: OK

**inserir 10**

```
                        4 [-1]
        2 [0]                                           8 [0]
1 [0]           3 [0]                   6 [0]                   9 [-1]
                                5 [0]           7 [0]                   10 [0]
```

Pré-ordem: `4(-1) 2(0) 1(0) 3(0) 8(0) 6(0) 5(0) 7(0) 9(-1) 10(0)`

Validação estrutural: OK

**inserir 11**

```
                        4 [-1]
        2 [0]                                           8 [0]
1 [0]           3 [0]                   6 [0]                           10 [0]
                                5 [0]           7 [0]           9 [0]           11 [0]
```

Pré-ordem: `4(-1) 2(0) 1(0) 3(0) 8(0) 6(0) 5(0) 7(0) 10(0) 9(0) 11(0)`

Validação estrutural: OK

**inserir 12**

```
                                                               8 [0]
                           4 [0]                                                 10 [-1]
         2 [0]                               6 [0]                      9 [0]             11 [-1]
1 [0]             3 [0]             5 [0]             7 [0]                                        12 [0]
```

Pré-ordem: `8(0) 4(0) 2(0) 1(0) 3(0) 6(0) 5(0) 7(0) 10(-1) 9(0) 11(-1) 12(0)`

Validação estrutural: OK

**inserir 13**

```
                                                               8 [0]
                           4 [0]                                                 10 [-1]
         2 [0]                               6 [0]                      9 [0]                      12 [0]
1 [0]             3 [0]             5 [0]             7 [0]                               11 [0]            13 [0]
```

Pré-ordem: `8(0) 4(0) 2(0) 1(0) 3(0) 6(0) 5(0) 7(0) 10(-1) 9(0) 12(0) 11(0) 13(0)`

Validação estrutural: OK

**inserir 14**

```
                                                               8 [0]
                           4 [0]                                                                   12 [0]
         2 [0]                               6 [0]                               10 [0]                     13 [-1]
1 [0]             3 [0]             5 [0]             7 [0]             9 [0]             11 [0]                     14 [0]
```

Pré-ordem: `8(0) 4(0) 2(0) 1(0) 3(0) 6(0) 5(0) 7(0) 12(0) 10(0) 9(0) 11(0) 13(-1) 14(0)`

Validação estrutural: OK

### Ações

**inserir 15**

```
                                                        8 [0]
                        4 [0]                                                           12 [0]
        2 [0]                           6 [0]                           10 [0]                          14 [0]
1 [0]           3 [0]           5 [0]           7 [0]           9 [0]           11 [0]          13 [0]          15 [0]
```

Pré-ordem: `8(0) 4(0) 2(0) 1(0) 3(0) 6(0) 5(0) 7(0) 12(0) 10(0) 9(0) 11(0) 14(0) 13(0) 15(0)`

Validação estrutural: OK

Esperado: `8(0) 4(0) 2(0) 1(0) 3(0) 6(0) 5(0) 7(0) 12(0) 10(0) 9(0) 11(0) 14(0) 13(0) 15(0)` → ✅ confere

---

## S02 – Inserir de 15 até 1 em ordem decrescente

### Construção

**inserir 15**

```
15 [0]
```

Pré-ordem: `15(0)`

Validação estrutural: OK

**inserir 14**

```
        15 [1]
14 [0]
```

Pré-ordem: `15(1) 14(0)`

Validação estrutural: OK

**inserir 13**

```
        14 [0]
13 [0]          15 [0]
```

Pré-ordem: `14(0) 13(0) 15(0)`

Validação estrutural: OK

**inserir 12**

```
                14 [1]
        13 [1]          15 [0]
12 [0]
```

Pré-ordem: `14(1) 13(1) 12(0) 15(0)`

Validação estrutural: OK

**inserir 11**

```
                        14 [1]
        12 [0]                  15 [0]
11 [0]          13 [0]
```

Pré-ordem: `14(1) 12(0) 11(0) 13(0) 15(0)`

Validação estrutural: OK

**inserir 10**

```
                12 [0]
        11 [1]                  14 [0]
10 [0]                  13 [0]          15 [0]
```

Pré-ordem: `12(0) 11(1) 10(0) 14(0) 13(0) 15(0)`

Validação estrutural: OK

**inserir 9**

```
                        12 [0]
        10 [0]                          14 [0]
9 [0]           11 [0]          13 [0]          15 [0]
```

Pré-ordem: `12(0) 10(0) 9(0) 11(0) 14(0) 13(0) 15(0)`

Validação estrutural: OK

**inserir 8**

```
                                12 [1]
                10 [1]                          14 [0]
        9 [1]           11 [0]          13 [0]          15 [0]
8 [0]
```

Pré-ordem: `12(1) 10(1) 9(1) 8(0) 11(0) 14(0) 13(0) 15(0)`

Validação estrutural: OK

**inserir 7**

```
                                        12 [1]
                        10 [1]                          14 [0]
        8 [0]                   11 [0]          13 [0]          15 [0]
7 [0]           9 [0]
```

Pré-ordem: `12(1) 10(1) 8(0) 7(0) 9(0) 11(0) 14(0) 13(0) 15(0)`

Validação estrutural: OK

**inserir 6**

```
                                                12 [1]
                8 [0]                                           14 [0]
        7 [1]                   10 [0]                  13 [0]          15 [0]
6 [0]                   9 [0]           11 [0]
```

Pré-ordem: `12(1) 8(0) 7(1) 6(0) 10(0) 9(0) 11(0) 14(0) 13(0) 15(0)`

Validação estrutural: OK

**inserir 5**

```
                                                        12 [1]
                        8 [0]                                           14 [0]
        6 [0]                           10 [0]                  13 [0]          15 [0]
5 [0]           7 [0]           9 [0]           11 [0]
```

Pré-ordem: `12(1) 8(0) 6(0) 5(0) 7(0) 10(0) 9(0) 11(0) 14(0) 13(0) 15(0)`

Validação estrutural: OK

**inserir 4**

```
                                8 [0]
                6 [1]                                           12 [0]
        5 [1]           7 [0]                   10 [0]                          14 [0]
4 [0]                                   9 [0]           11 [0]          13 [0]          15 [0]
```

Pré-ordem: `8(0) 6(1) 5(1) 4(0) 7(0) 12(0) 10(0) 9(0) 11(0) 14(0) 13(0) 15(0)`

Validação estrutural: OK

**inserir 3**

```
                                        8 [0]
                        6 [1]                                           12 [0]
        4 [0]                   7 [0]                   10 [0]                          14 [0]
3 [0]           5 [0]                           9 [0]           11 [0]          13 [0]          15 [0]
```

Pré-ordem: `8(0) 6(1) 4(0) 3(0) 5(0) 7(0) 12(0) 10(0) 9(0) 11(0) 14(0) 13(0) 15(0)`

Validação estrutural: OK

**inserir 2**

```
                                                8 [0]
                4 [0]                                                           12 [0]
        3 [1]                   6 [0]                           10 [0]                          14 [0]
2 [0]                   5 [0]           7 [0]           9 [0]           11 [0]          13 [0]          15 [0]
```

Pré-ordem: `8(0) 4(0) 3(1) 2(0) 6(0) 5(0) 7(0) 12(0) 10(0) 9(0) 11(0) 14(0) 13(0) 15(0)`

Validação estrutural: OK

### Ações

**inserir 1**

```
                                                        8 [0]
                        4 [0]                                                           12 [0]
        2 [0]                           6 [0]                           10 [0]                          14 [0]
1 [0]           3 [0]           5 [0]           7 [0]           9 [0]           11 [0]          13 [0]          15 [0]
```

Pré-ordem: `8(0) 4(0) 2(0) 1(0) 3(0) 6(0) 5(0) 7(0) 12(0) 10(0) 9(0) 11(0) 14(0) 13(0) 15(0)`

Validação estrutural: OK

Esperado: `8(0) 4(0) 2(0) 1(0) 3(0) 6(0) 5(0) 7(0) 12(0) 10(0) 9(0) 11(0) 14(0) 13(0) 15(0)` → ✅ confere

---

## S03 – Carga com 100000 chaves crescentes

- Inserção de 100000 chaves: 17 ms
- Tamanho: 100000
- Altura (contando arestas): 16 (mínimo 16, limite ≈ 22,9) → ✅
- Validação estrutural após as inserções: OK
- Remoção de todas em ordem aleatória (seed 42): 47 ms
- Árvore vazia no final: sim, tamanho 0 → ✅

---

## E01 – Inserir 3, 33, 11 e 9 na árvore do slide

### Construção

**inserir 40**

```
40 [0]
```

Pré-ordem: `40(0)`

Validação estrutural: OK

**inserir 12**

```
        40 [1]
12 [0]
```

Pré-ordem: `40(1) 12(0)`

Validação estrutural: OK

**inserir 60**

```
        40 [0]
12 [0]          60 [0]
```

Pré-ordem: `40(0) 12(0) 60(0)`

Validação estrutural: OK

**inserir 10**

```
                40 [1]
        12 [1]          60 [0]
10 [0]
```

Pré-ordem: `40(1) 12(1) 10(0) 60(0)`

Validação estrutural: OK

**inserir 30**

```
                        40 [1]
        12 [0]                  60 [0]
10 [0]          30 [0]
```

Pré-ordem: `40(1) 12(0) 10(0) 30(0) 60(0)`

Validação estrutural: OK

**inserir 70**

```
                           40 [0]
         12 [0]                     60 [-1]
10 [0]            30 [0]                     70 [0]
```

Pré-ordem: `40(0) 12(0) 10(0) 30(0) 60(-1) 70(0)`

Validação estrutural: OK

**inserir 5**

```
                                    40 [1]
                  12 [1]                     60 [-1]
         10 [1]            30 [0]                     70 [0]
5 [0]
```

Pré-ordem: `40(1) 12(1) 10(1) 5(0) 30(0) 60(-1) 70(0)`

Validação estrutural: OK

**inserir 35**

```
                                             40 [1]
                  12 [0]                              60 [-1]
         10 [1]            30 [-1]                             70 [0]
5 [0]                               35 [0]
```

Pré-ordem: `40(1) 12(0) 10(1) 5(0) 30(-1) 35(0) 60(-1) 70(0)`

Validação estrutural: OK

### Ações

**mostrar**

```
                                             40 [1]
                  12 [0]                              60 [-1]
         10 [1]            30 [-1]                             70 [0]
5 [0]                               35 [0]
```

Pré-ordem: `40(1) 12(0) 10(1) 5(0) 30(-1) 35(0) 60(-1) 70(0)`

Validação estrutural: OK

Esperado: `40(1) 12(0) 10(1) 5(0) 30(-1) 35(0) 60(-1) 70(0)` → ✅ confere

**inserir 3**

```
                                                      40 [1]
                           12 [0]                              60 [-1]
         5 [0]                      30 [-1]                             70 [0]
3 [0]             10 [0]                     35 [0]
```

Pré-ordem: `40(1) 12(0) 5(0) 3(0) 10(0) 30(-1) 35(0) 60(-1) 70(0)`

Validação estrutural: OK

Esperado: `40(1) 12(0) 5(0) 3(0) 10(0) 30(-1) 35(0) 60(-1) 70(0)` → ✅ confere

**inserir 33**

```
                                                               40 [1]
                           12 [0]                                       60 [-1]
         5 [0]                               33 [0]                              70 [0]
3 [0]             10 [0]            30 [0]            35 [0]
```

Pré-ordem: `40(1) 12(0) 5(0) 3(0) 10(0) 33(0) 30(0) 35(0) 60(-1) 70(0)`

Validação estrutural: OK

Esperado: `40(1) 12(0) 5(0) 3(0) 10(0) 33(0) 30(0) 35(0) 60(-1) 70(0)` → ✅ confere

**inserir 11**

```
                                    12 [0]
         5 [-1]                                                         40 [0]
3 [0]             10 [-1]                             33 [0]                     60 [-1]
                           11 [0]            30 [0]            35 [0]                     70 [0]
```

Pré-ordem: `12(0) 5(-1) 3(0) 10(-1) 11(0) 40(0) 33(0) 30(0) 35(0) 60(-1) 70(0)`

Validação estrutural: OK

Esperado: `12(0) 5(-1) 3(0) 10(-1) 11(0) 40(0) 33(0) 30(0) 35(0) 60(-1) 70(0)` → ✅ confere

**inserir 9**

```
                                             12 [0]
         5 [-1]                                                                  40 [0]
3 [0]                      10 [0]                              33 [0]                     60 [-1]
                  9 [0]             11 [0]            30 [0]            35 [0]                     70 [0]
```

Pré-ordem: `12(0) 5(-1) 3(0) 10(0) 9(0) 11(0) 40(0) 33(0) 30(0) 35(0) 60(-1) 70(0)`

Validação estrutural: OK

Esperado: `12(0) 5(-1) 3(0) 10(0) 9(0) 11(0) 40(0) 33(0) 30(0) 35(0) 60(-1) 70(0)` → ✅ confere

---

## E02 – Remover 22, 31, 12, 7 e 20 da árvore do slide

### Construção

**inserir 8**

```
8 [0]
```

Pré-ordem: `8(0)`

Validação estrutural: OK

**inserir 3**

```
       8 [1]
3 [0]
```

Pré-ordem: `8(1) 3(0)`

Validação estrutural: OK

**inserir 20**

```
        8 [0]
3 [0]           20 [0]
```

Pré-ordem: `8(0) 3(0) 20(0)`

Validação estrutural: OK

**inserir 2**

```
                8 [1]
        3 [1]           20 [0]
2 [0]
```

Pré-ordem: `8(1) 3(1) 2(0) 20(0)`

Validação estrutural: OK

**inserir 6**

```
                        8 [1]
        3 [0]                   20 [0]
2 [0]           6 [0]
```

Pré-ordem: `8(1) 3(0) 2(0) 6(0) 20(0)`

Validação estrutural: OK

**inserir 11**

```
                        8 [0]
        3 [0]                           20 [1]
2 [0]           6 [0]           11 [0]
```

Pré-ordem: `8(0) 3(0) 2(0) 6(0) 20(1) 11(0)`

Validação estrutural: OK

**inserir 29**

```
                        8 [0]
        3 [0]                           20 [0]
2 [0]           6 [0]           11 [0]          29 [0]
```

Pré-ordem: `8(0) 3(0) 2(0) 6(0) 20(0) 11(0) 29(0)`

Validação estrutural: OK

**inserir 7**

```
                                8 [1]
        3 [-1]                                  20 [0]
2 [0]           6 [-1]                  11 [0]          29 [0]
                        7 [0]
```

Pré-ordem: `8(1) 3(-1) 2(0) 6(-1) 7(0) 20(0) 11(0) 29(0)`

Validação estrutural: OK

**inserir 10**

```
                                8 [0]
        3 [-1]                                          20 [1]
2 [0]           6 [-1]                          11 [1]          29 [0]
                        7 [0]           10 [0]
```

Pré-ordem: `8(0) 3(-1) 2(0) 6(-1) 7(0) 20(1) 11(1) 10(0) 29(0)`

Validação estrutural: OK

**inserir 12**

```
                                8 [0]
        3 [-1]                                                  20 [1]
2 [0]           6 [-1]                          11 [0]                  29 [0]
                        7 [0]           10 [0]          12 [0]
```

Pré-ordem: `8(0) 3(-1) 2(0) 6(-1) 7(0) 20(1) 11(0) 10(0) 12(0) 29(0)`

Validação estrutural: OK

**inserir 24**

```
                                8 [0]
        3 [-1]                                                  20 [0]
2 [0]           6 [-1]                          11 [0]                          29 [1]
                        7 [0]           10 [0]          12 [0]          24 [0]
```

Pré-ordem: `8(0) 3(-1) 2(0) 6(-1) 7(0) 20(0) 11(0) 10(0) 12(0) 29(1) 24(0)`

Validação estrutural: OK

**inserir 32**

```
                                8 [0]
        3 [-1]                                                  20 [0]
2 [0]           6 [-1]                          11 [0]                          29 [0]
                        7 [0]           10 [0]          12 [0]          24 [0]          32 [0]
```

Pré-ordem: `8(0) 3(-1) 2(0) 6(-1) 7(0) 20(0) 11(0) 10(0) 12(0) 29(0) 24(0) 32(0)`

Validação estrutural: OK

**inserir 9**

```
                                8 [-1]
        3 [-1]                                                          20 [1]
2 [0]           6 [-1]                                  11 [1]                          29 [0]
                        7 [0]                   10 [1]          12 [0]          24 [0]          32 [0]
                                        9 [0]
```

Pré-ordem: `8(-1) 3(-1) 2(0) 6(-1) 7(0) 20(1) 11(1) 10(1) 9(0) 12(0) 29(0) 24(0) 32(0)`

Validação estrutural: OK

**inserir 22**

```
                                8 [-1]
        3 [-1]                                                          20 [0]
2 [0]           6 [-1]                                  11 [1]                                  29 [1]
                        7 [0]                   10 [1]          12 [0]                  24 [1]          32 [0]
                                        9 [0]                                   22 [0]
```

Pré-ordem: `8(-1) 3(-1) 2(0) 6(-1) 7(0) 20(0) 11(1) 10(1) 9(0) 12(0) 29(1) 24(1) 22(0) 32(0)`

Validação estrutural: OK

**inserir 31**

```
                                8 [-1]
        3 [-1]                                                          20 [0]
2 [0]           6 [-1]                                  11 [1]                                  29 [0]
                        7 [0]                   10 [1]          12 [0]                  24 [1]                  32 [1]
                                        9 [0]                                   22 [0]                  31 [0]
```

Pré-ordem: `8(-1) 3(-1) 2(0) 6(-1) 7(0) 20(0) 11(1) 10(1) 9(0) 12(0) 29(0) 24(1) 22(0) 32(1) 31(0)`

Validação estrutural: OK

### Ações

**mostrar**

```
                                8 [-1]
        3 [-1]                                                          20 [0]
2 [0]           6 [-1]                                  11 [1]                                  29 [0]
                        7 [0]                   10 [1]          12 [0]                  24 [1]                  32 [1]
                                        9 [0]                                   22 [0]                  31 [0]
```

Pré-ordem: `8(-1) 3(-1) 2(0) 6(-1) 7(0) 20(0) 11(1) 10(1) 9(0) 12(0) 29(0) 24(1) 22(0) 32(1) 31(0)`

Validação estrutural: OK

Esperado: `8(-1) 3(-1) 2(0) 6(-1) 7(0) 20(0) 11(1) 10(1) 9(0) 12(0) 29(0) 24(1) 22(0) 32(1) 31(0)` → ✅ confere

**remover 22**

Retorno: removido

```
                                    8 [-1]
         3 [-1]                                                                  20 [0]
2 [0]             6 [-1]                                       11 [1]                              29 [-1]
                           7 [0]                      10 [1]            12 [0]            24 [0]                     32 [1]
                                             9 [0]                                                          31 [0]
```

Pré-ordem: `8(-1) 3(-1) 2(0) 6(-1) 7(0) 20(0) 11(1) 10(1) 9(0) 12(0) 29(-1) 24(0) 32(1) 31(0)`

Validação estrutural: OK

Esperado: `8(-1) 3(-1) 2(0) 6(-1) 7(0) 20(0) 11(1) 10(1) 9(0) 12(0) 29(-1) 24(0) 32(1) 31(0)` → ✅ confere

**remover 31**

Retorno: removido

```
                                8 [-1]
        3 [-1]                                                          20 [1]
2 [0]           6 [-1]                                  11 [1]                          29 [0]
                        7 [0]                   10 [1]          12 [0]          24 [0]          32 [0]
                                        9 [0]
```

Pré-ordem: `8(-1) 3(-1) 2(0) 6(-1) 7(0) 20(1) 11(1) 10(1) 9(0) 12(0) 29(0) 24(0) 32(0)`

Validação estrutural: OK

Esperado: `8(-1) 3(-1) 2(0) 6(-1) 7(0) 20(1) 11(1) 10(1) 9(0) 12(0) 29(0) 24(0) 32(0)` → ✅ confere

**remover 12**

Retorno: removido

```
                                8 [0]
        3 [-1]                                                  20 [0]
2 [0]           6 [-1]                          10 [0]                          29 [0]
                        7 [0]           9 [0]           11 [0]          24 [0]          32 [0]
```

Pré-ordem: `8(0) 3(-1) 2(0) 6(-1) 7(0) 20(0) 10(0) 9(0) 11(0) 29(0) 24(0) 32(0)`

Validação estrutural: OK

Esperado: `8(0) 3(-1) 2(0) 6(-1) 7(0) 20(0) 10(0) 9(0) 11(0) 29(0) 24(0) 32(0)` → ✅ confere

**remover 7**

Retorno: removido

```
                        8 [-1]
        3 [0]                                           20 [0]
2 [0]           6 [0]                   10 [0]                          29 [0]
                                9 [0]           11 [0]          24 [0]          32 [0]
```

Pré-ordem: `8(-1) 3(0) 2(0) 6(0) 20(0) 10(0) 9(0) 11(0) 29(0) 24(0) 32(0)`

Validação estrutural: OK

Esperado: `8(-1) 3(0) 2(0) 6(0) 20(0) 10(0) 9(0) 11(0) 29(0) 24(0) 32(0)` → ✅ confere

**remover 20**

Retorno: removido

```
                           8 [-1]
         3 [0]                                                 24 [0]
2 [0]             6 [0]                      10 [0]                     29 [-1]
                                    9 [0]             11 [0]                     32 [0]
```

Pré-ordem: `8(-1) 3(0) 2(0) 6(0) 24(0) 10(0) 9(0) 11(0) 29(-1) 32(0)`

Validação estrutural: OK

Esperado: `8(-1) 3(0) 2(0) 6(0) 24(0) 10(0) 9(0) 11(0) 29(-1) 32(0)` → ✅ confere

---

## Resumo

**Aprovados:** 34 · **Reprovados:** 0

| Teste | Descrição | Resultado |
|---|---|---|
| [T01](#t01) | Árvore vazia | ✅ passou |
| [T02](#t02) | Duplicata e remoção inexistente | ✅ passou |
| [T03](#t03) | Busca (árvore final do T10) | ✅ passou |
| [T04](#t04) | RES em 10 | ✅ passou |
| [T05](#t05) | RSD em 30 | ✅ passou |
| [T06](#t06) | RDE em 10 | ✅ passou |
| [T07](#t07) | RDD em 30 | ✅ passou |
| [T08](#t08) | RES com subárvore movida | ✅ passou |
| [T09](#t09) | RSD com subárvore movida | ✅ passou |
| [T10](#t10) | RDE, neto termina com +1 | ✅ passou |
| [T11](#t11) | RDE, neto termina com −1 | ✅ passou |
| [T12](#t12) | RDD, neto termina com +1 | ✅ passou |
| [T13](#t13) | RDD, neto termina com −1 | ✅ passou |
| [T14](#t14) | Parada da propagação | ✅ passou |
| [T15](#t15) | Rotação fora da raiz | ✅ passou |
| [T16](#t16) | Sequência do slide | ✅ passou |
| [R01](#r01) | Folha, sem rotação | ✅ passou |
| [R02](#r02) | Folha → RES | ✅ passou |
| [R03](#r03) | Folha → RSD | ✅ passou |
| [R04](#r04) | Folha → RDE | ✅ passou |
| [R05](#r05) | Folha → RDD | ✅ passou |
| [R06](#r06) | Nó com 1 filho | ✅ passou |
| [R07](#r07) | RES com filho de FB = 0 | ✅ passou |
| [R08](#r08) | RSD com filho de FB = 0 | ✅ passou |
| [R09](#r09) | Duas rotações numa única remoção (cascata) | ✅ passou |
| [R10](#r10) | Remover nó interno com 2 filhos | ✅ passou |
| [R11](#r11) | Remover raiz com 2 filhos | ✅ passou |
| [R12](#r12) | Remoção de 2 filhos que gera rotação | ✅ passou |
| [B09](#b09) | Sequência longa de remoção (Ex2 do slide) | ✅ passou |
| [S01](#s01) | Inserir de 1 a 15 em ordem crescente | ✅ passou |
| [S02](#s02) | Inserir de 15 até 1 em ordem decrescente | ✅ passou |
| [S03](#s03) | Carga com 100000 chaves crescentes | ✅ passou |
| [E01](#e01) | Inserir 3, 33, 11 e 9 na árvore do slide | ✅ passou |
| [E02](#e02) | Remover 22, 31, 12, 7 e 20 da árvore do slide | ✅ passou |
