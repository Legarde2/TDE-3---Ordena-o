# Análise Comparativa de Algoritmos de Ordenação (RPEC10)

## Objetivo

Este projeto visa estudar e implementar seis algoritmos de ordenação, instrumentando-os para registrar o número de trocas de elementos e o número de iterações do laço principal. 
Em seguida, realizamos uma comparação de desempenho utilizando três cenários de distribuição de dados: desordenado, já ordenado e inversamente ordenado.

## Algoritmos Implementados

1.  **Comb Sort**
2.  **Gnome Sort**
3.  **Bucket Sort**
4.  **Bubble Sort com Flag de Parada** 
5.  **Selection Sort** 
6.  **Cocktail Sort** 

## Vetores de Teste

Todos os vetores possuem $N=20$ elementos.

| Cenário | Vetor | Descrição |
| :---: | :--- | :--- |
| **Vetor 1** | `{12, 18, 9, 25, 17, 31, 22, 27, 16, 13, 19, 23, 20, 30, 14, 11, 15, 24, 26, 28}` | **Desordenado ** |
| **Vetor 2** | `{5, 7, 9, 10, 12, 14, 15, 17, 19, 21, 22, 23, 24, 25, 27, 28, 29, 30, 31, 32}` | **Quase Ordenado ** |
| **Vetor 3** | `{99, 85, 73, 60, 50, 40, 35, 30, 25, 20, 15, 14, 13, 12, 11, 10, 9, 8, 7, 6}` | **Inversamente Ordenado ** |

---

## Resultados Detalhados da Execução (Dados Gerados pelo Computador)

### Tabela de Desempenho (Trocas / Iterações)

| Algoritmo | Vetor 1 (Desord.) | Vetor 2 (Ordenado) | Vetor 3 (Inv. Ordenado) |
| :--- | :---: | :---: | :---: |
| **Bubble Sort (Flag)** | 78 / 15 | 0 / 1 | 190 / 19 |
| **Selection Sort** | 18 / 19 | 0 / 19 | 10 / 19 |
| **Cocktail Sort** | 78 / 6 | 0 / 1 | 190 / 10 |
| **Comb Sort** | 22 / 9 | 0 / 8 | 18 / 9 |
| **Gnome Sort** | 78 / 174 | 0 / 19 | 190 / 380 |
| **Bucket Sort** | 0 / 20 | 0 / 20 | 0 / 20 |

### Ranqueamento por **Menos Trocas** (Com base nos dados acima)

| Posição | Vetor 1 (Desordenado) | Vetor 2 (Ordenado) | Vetor 3 (Inv. Ordenado) |
| :---: | :--- | :--- | :--- |
| **1º** | **Bucket Sort (0)** | **Todos (0)** | **Bucket Sort (0)** |
| **2º** | Selection Sort (18) | - | Selection Sort (10) |
| **3º** | Comb Sort (22) | - | Comb Sort (18) |
| **4º** | Bubble Sort/Cocktail/Gnome (78) | - | Bubble Sort/Cocktail/Gnome (190) |

### Ranqueamento por **Menos Iterações** (Com base nos dados acima)

| Posição | Vetor 1 (Desordenado) | Vetor 2 (Ordenado) | Vetor 3 (Inv. Ordenado) |
| :---: | :--- | :--- | :--- |
| **1º** | **Cocktail Sort (6)** | **Bubble Sort/Cocktail (1)** | **Comb Sort (9)** |
| **2º** | Comb Sort (9) | **Comb Sort (8)** | Cocktail Sort (10) |
| **3º** | Bubble Sort (Flag) (15) | Selection Sort/Gnome (19) | Selection Sort/Bubble Sort (19) |
| **4º** | Selection Sort (19) | Bucket Sort (20) | Bucket Sort (20) |
| **5º** | Bucket Sort (20) | - | Gnome Sort (380) |

---

## Análise Final: Quem Foi Melhor e Para Qual Situação (Atualizada)

Esta análise sintetiza o desempenho dos algoritmos com base nas métricas de trocas e iterações dos seus resultados:

| Situação | Melhor Algoritmo | Métrica | Porquê |
| :--- | :--- | :--- | :--- |
| **Dados Quase/Já Ordenados** | **Bubble Sort (Flag) / Cocktail Sort** | Iterações (1) | A presença da *flag* de parada é fundamental, permitindo que o algoritmo finalize na primeira passagem, alcançando $O(N)$ no melhor caso. O Comb Sort também teve bom desempenho (8 iterações). |
| **Dados Desordenados/Inversos (Eficiência de Rodadas)** | **Cocktail Sort** (Vetor 1) / **Comb Sort** (Vetor 3) | Iterações (6 e 9) | O **Cocktail Sort** surpreendeu no Vetor 1 com apenas 6 iterações, mostrando-se muito eficiente em vetores mistos. No pior caso (Vetor 3), o **Comb Sort** (9) foi o melhor, demonstrando ser a escolha mais robusta para reduzir rodadas do laço principal. |
| **Custo de Troca Elevado (Movimentação)** | **Selection Sort** | Trocas (10-18) | Manteve-se consistentemente com o menor número de trocas entre os algoritmos de comparação (máximo N-1 trocas), sendo a melhor opção quando o custo de **trocar** elementos é a maior preocupação. |
| **Desempenho Geral em Trocas** | **Bucket Sort** | Trocas (0) | Ao realocar elementos em vez de trocá-los, o Bucket Sort domina a métrica de "trocas". |
| **Pior Desempenho em Iterações** | **Gnome Sort** | Iterações (Alto) | Essa desgraça de movimentação inflaciona a contagem de iterações (até 380), sendo o menos eficiente em ambos os cenários de desordem. |
