import java.util.Arrays;
import java.util.List;
import java.util.LinkedList;
import java.util.Collections;

public class AlgoritmosOrdenacao {

    // 1. Implementação dos Algoritmos Instrumentados

    // Bubble Sort

    public static ResultadoOrdenacao bubbleSortComFlag(int tamanho, int[] vetor) {
        long numTrocas = 0;
        long numIteracoes = 0;
        boolean trocou;
        int temp;

        for (int i = 0; i < tamanho - 1; i++) {
            numIteracoes++;
            trocou = false;
            for (int j = 1; j < tamanho - i; j++) {
                if (vetor[j - 1] > vetor[j]) {
                    // trocar os elementos
                    temp = vetor[j - 1];
                    vetor[j - 1] = vetor[j];
                    vetor[j] = temp;
                    numTrocas++;
                    trocou = true;
                }
            }
            if (!trocou) {
                break; // Flag de parada
            }
        }
        return new ResultadoOrdenacao("Bubble Sort (Flag)", vetor, numTrocas, numIteracoes);
    }

    // Selection Sort

    public static ResultadoOrdenacao selectionSort(int tamanho, int[] vetor) {
        long numTrocas = 0;
        long numIteracoes = 0;
        int minIndex;
        int temp;

        for (int i = 0; i < tamanho - 1; i++) {
            numIteracoes++;
            minIndex = i;

            for (int j = i + 1; j < tamanho; j++) {
                if (vetor[j] < vetor[minIndex]) {
                    minIndex = j;
                }
            }

            if (minIndex != i) {
                temp = vetor[i];
                vetor[i] = vetor[minIndex];
                vetor[minIndex] = temp;
                numTrocas++;
            }
        }
        return new ResultadoOrdenacao("Selection Sort", vetor, numTrocas, numIteracoes);
    }

    // Cocktail Sort

    public static ResultadoOrdenacao cocktailSort(int tamanho, int[] vetor) {
        long numTrocas = 0;
        long numIteracoes = 0;
        boolean trocou = true;
        int inicio = 0;
        int fim = tamanho - 1;
        int temp;

        while (trocou) {
            numIteracoes++;
            trocou = false;

            // Passagem da esquerda para a direita
            for (int i = inicio; i < fim; i++) {
                if (vetor[i] > vetor[i + 1]) {
                    temp = vetor[i];
                    vetor[i] = vetor[i + 1];
                    vetor[i + 1] = temp;
                    numTrocas++;
                    trocou = true;
                }
            }

            if (!trocou) {
                break; // Vetor já ordenado
            }

            trocou = false;
            fim--; // Último elemento já está na posição correta

            // Passagem da direita para a esquerda
            for (int i = fim; i > inicio; i--) {
                if (vetor[i] < vetor[i - 1]) {
                    temp = vetor[i];
                    vetor[i] = vetor[i - 1];
                    vetor[i - 1] = temp;
                    numTrocas++;
                    trocou = true;
                }
            }
            inicio++; // Primeiro elemento já está na posição correta
        }
        return new ResultadoOrdenacao("Cocktail Sort", vetor, numTrocas, numIteracoes);
    }

    // Comb Sort

    public static ResultadoOrdenacao combSort(int tamanho, int[] vetor) {
        long numTrocas = 0;
        long numIteracoes = 0;
        int gap = tamanho;
        double shrink = 1.3;
        boolean trocou = true;
        int temp;

        while (gap != 1 || trocou) {
            numIteracoes++;
            // Atualiza o gap
            gap = (int) (gap / shrink);
            if (gap < 1) {
                gap = 1;
            }

            trocou = false;

            // Compara elementos com o gap atual
            for (int i = 0; i < tamanho - gap; i++) {
                if (vetor[i] > vetor[i + gap]) {
                    temp = vetor[i];
                    vetor[i] = vetor[i + gap];
                    vetor[i + gap] = temp;
                    numTrocas++;
                    trocou = true;
                }
            }
        }
        return new ResultadoOrdenacao("Comb Sort", vetor, numTrocas, numIteracoes);
    }

    // Gnome Sort

    public static ResultadoOrdenacao gnomeSort(int tamanho, int[] vetor) {
        long numTrocas = 0;
        long numIteracoes = 0;
        int index = 0;
        int temp;

        while (index < tamanho) {
            numIteracoes++;
            if (index == 0) {
                index++;
            }
            if (vetor[index] >= vetor[index - 1]) {
                index++;
            } else {
                temp = vetor[index];
                vetor[index] = vetor[index - 1];
                vetor[index - 1] = temp;
                numTrocas++;
                index--;
            }
        }
        return new ResultadoOrdenacao("Gnome Sort", vetor, numTrocas, numIteracoes);
    }

    //Bucket Sort

    public static ResultadoOrdenacao bucketSort(int tamanho, int[] vetor) {
        long numIteracoes = 0; // Contamos apenas a iteração do laço de distribuição

        if (tamanho <= 0) {
            return new ResultadoOrdenacao("Bucket Sort", vetor, 0, 0);
        }

        // 1. Encontrar o valor máximo
        int maxVal = vetor[0];
        for (int val : vetor) {
            if (val > maxVal) maxVal = val;
        }

        // 2. Criar buckets
        int numBuckets = 5; // Escolha arbitrária, N/4 ou 5 para N=20
        List<Integer>[] buckets = new List[numBuckets];
        for (int i = 0; i < numBuckets; i++) {
            buckets[i] = new LinkedList<>();
        }

        // 3. Colocar elementos nos buckets
        for (int val : vetor) {
            numIteracoes++;
            // Função de Hashing
            int bucketIndex = (int) (val * numBuckets / (maxVal + 1.0));
            buckets[bucketIndex].add(val);
        }

        // 4. Ordenar cada bucket (Usando Insertion Sort ou Collections.sort para simplificar)
        for (List<Integer> bucket : buckets) {
            Collections.sort(bucket);
            // Não contamos aqui para focar nas métricas pedidas.
        }

        // 5. Concatenar os buckets
        int index = 0;
        for (List<Integer> bucket : buckets) {
            for (int val : bucket) {
                vetor[index++] = val;
            }
        }
        // No Bucket Sort, a métrica de "trocas" é 0.
        return new ResultadoOrdenacao("Bucket Sort", vetor, 0, numIteracoes);
    }


    public static void main(String[] args) {

        // Vetores de teste
        int[] vetor1 = {12, 18, 9, 25, 17, 31, 22, 27, 16, 13, 19, 23, 20, 30, 14, 11, 15, 24, 26, 28};
        int[] vetor2 = {5, 7, 9, 10, 12, 14, 15, 17, 19, 21, 22, 23, 24, 25, 27, 28, 29, 30, 31, 32};
        int[] vetor3 = {99, 85, 73, 60, 50, 40, 35, 30, 25, 20, 15, 14, 13, 12, 11, 10, 9, 8, 7, 6};

        // Vetores de teste com cópias
        List<int[]> vetoresTeste = Arrays.asList(vetor1, vetor2, vetor3);
        List<String> nomesVetores = Arrays.asList("Vetor 1 (Desordenado)", "Vetor 2 (Ordenado)", "Vetor 3 (Inv. Ordenado)");

        System.out.println("        ANÁLISE COMPARATIVA DE ALGORITMOS DE ORDENAÇÃO");

        // Estrutura para armazenar todos os resultados para ranqueamento
        List<ResultadoOrdenacao> resultadosVetor1 = new LinkedList<>();
        List<ResultadoOrdenacao> resultadosVetor2 = new LinkedList<>();
        List<ResultadoOrdenacao> resultadosVetor3 = new LinkedList<>();

        for (int i = 0; i < vetoresTeste.size(); i++) {
            int[] vetorOriginal = vetoresTeste.get(i);
            int tamanho = vetorOriginal.length;
            List<ResultadoOrdenacao> resultadosAtuais =
                    (i == 0) ? resultadosVetor1 : (i == 1) ? resultadosVetor2 : resultadosVetor3;

            System.out.println("\n--- TESTE: " + nomesVetores.get(i) + " --- (Tamanho: " + tamanho + ")");

            // Lista de funções a serem testadas
            List<java.util.function.Function<int[], ResultadoOrdenacao>> funcoes = Arrays.asList(
                    (v) -> bubbleSortComFlag(tamanho, v),
                    (v) -> selectionSort(tamanho, v),
                    (v) -> cocktailSort(tamanho, v),
                    (v) -> combSort(tamanho, v),
                    (v) -> gnomeSort(tamanho, v),
                    (v) -> bucketSort(tamanho, v)
            );

            // Executar e armazenar resultados
            for (java.util.function.Function<int[], ResultadoOrdenacao> funcao : funcoes) {
                // Cria uma cópia limpa do vetor original para cada teste
                int[] vetorCopia = Arrays.copyOf(vetorOriginal, tamanho);
                ResultadoOrdenacao resultado = funcao.apply(vetorCopia);
                resultadosAtuais.add(resultado);
                System.out.printf("%-20s: Trocas: %4d | Iterações: %4d%n",
                        resultado.nomeAlgoritmo, resultado.numTrocas, resultado.numIteracoes);
            }
        }

        // 3. Impressão das Tabelas de Ranqueamento (Gráficos Textuais)

        System.out.println("                 TABELAS DE RANQUEAMENTO FINAL");

        imprimirTabelaRanqueamento(resultadosVetor1, "Vetor 1 (Desordenado)");
        imprimirTabelaRanqueamento(resultadosVetor2, "Vetor 2 (Ordenado)");
        imprimirTabelaRanqueamento(resultadosVetor3, "Vetor 3 (Inversamente Ordenado)");

    }

    /**
     * Imprime a tabela de ranqueamento formatada (Menos Trocas e Menos Iterações).
     */
    private static void imprimirTabelaRanqueamento(List<ResultadoOrdenacao> resultados, String nomeVetor) {
        System.out.println("\n--- RANQUEAMENTO PARA " + nomeVetor.toUpperCase() + " ---");

        // Ranqueamento por Menos Trocas
        resultados.sort((r1, r2) -> Long.compare(r1.numTrocas, r2.numTrocas));
        System.out.println("\n[MELHOR DESEMPENHO: MENOS TROCAS]");
        System.out.printf("%-8s | %-20s | %s%n", "Posição", "Algoritmo", "Trocas");
        System.out.println("---------|----------------------|-------");
        for (int i = 0; i < resultados.size(); i++) {
            System.out.printf("%-8s | %-20s | %4d%n", (i + 1) + "º",
                    resultados.get(i).nomeAlgoritmo, resultados.get(i).numTrocas);
        }

        // Ranqueamento por Menos Iterações
        resultados.sort((r1, r2) -> Long.compare(r1.numIteracoes, r2.numIteracoes));
        System.out.println("\n[MELHOR DESEMPENHO: MENOS INTERAÇÕES (Laço Principal)]");
        System.out.printf("%-8s | %-20s | %s%n", "Posição", "Algoritmo", "Iterações");
        System.out.println("---------|----------------------|-----------");
        for (int i = 0; i < resultados.size(); i++) {
            System.out.printf("%-8s | %-20s | %4d%n", (i + 1) + "º",
                    resultados.get(i).nomeAlgoritmo, resultados.get(i).numIteracoes);
        }
    }
}