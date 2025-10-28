public class ResultadoOrdenacao {
    public int[] vetorOrdenado;
    public long numTrocas;
    public long numIteracoes; // Iterações do laço mais externo ou principal
    public String nomeAlgoritmo;

    public ResultadoOrdenacao(String nomeAlgoritmo, int[] vetorOrdenado, long numTrocas, long numIteracoes) {
        this.nomeAlgoritmo = nomeAlgoritmo;
        this.vetorOrdenado = vetorOrdenado;
        this.numTrocas = numTrocas;
        this.numIteracoes = numIteracoes;
    }
}
