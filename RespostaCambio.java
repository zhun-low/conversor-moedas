// Classe que guarda os dados da resposta da API
public class RespostaCambio {

    private String resultado;
    private String moedaBase;
    private String moedaDestino;
    private double taxa;
    private String dataAtualizacao;

    // Construtor que recebe todos os dados
    public RespostaCambio(String resultado, String moedaBase, String moedaDestino,
                          double taxa, String dataAtualizacao) {
        this.resultado = resultado;
        this.moedaBase = moedaBase;
        this.moedaDestino = moedaDestino;
        this.taxa = taxa;
        this.dataAtualizacao = dataAtualizacao;
    }

    // Metodos pra pegar os dados

    public String getResultado() {
        return resultado;
    }

    public String getMoedaBase() {
        return moedaBase;
    }

    public String getMoedaDestino() {
        return moedaDestino;
    }

    public double getTaxa() {
        return taxa;
    }

    public String getDataAtualizacao() {
        return dataAtualizacao;
    }

    // Ve se a requisicao deu certo
    public boolean foiSucesso() {
        return "success".equalsIgnoreCase(resultado);
    }

    @Override
    public String toString() {
        return String.format(
            "RespostaCambio{%s -> %s, taxa=%.4f, status=%s}",
            moedaBase, moedaDestino, taxa, resultado
        );
    }
}

