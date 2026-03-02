import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

// Classe que faz a chamada na API pra pegar as taxas de cambio
public class ServicoMoeda {

    // URL base da API
    private static final String URL_BASE = "https://v6.exchangerate-api.com/v6/af8fb6766f2b0e234f32abaf/pair/";

    private final HttpClient cliente;

    public ServicoMoeda() {
        this.cliente = HttpClient.newHttpClient();
    }

    // Busca a taxa de conversao entre duas moedas
    // Retorna so o numero da taxa
    public double buscarTaxa(String moedaDe, String moedaPara)
            throws IOException, InterruptedException {

        // Valida se as moedas sao aceitas
        ValidadorMoeda.validar(moedaDe, moedaPara);

        // Pega o JSON da API
        String json = buscarDadosAPI(moedaDe, moedaPara);

        // Extrai a taxa do JSON
        double taxa = AnalisadorJson.extrairTaxa(json);

        return taxa;
    }

    // Busca todas as informacoes da conversao
    // Retorna um objeto com todos os dados
    public RespostaCambio buscarInformacoes(String moedaDe, String moedaPara)
            throws IOException, InterruptedException {

        // Valida as moedas
        ValidadorMoeda.validar(moedaDe, moedaPara);

        // Pega o JSON
        String json = buscarDadosAPI(moedaDe, moedaPara);

        // Transforma o JSON em objeto
        RespostaCambio resposta = AnalisadorJson.analisar(json);

        return resposta;
    }

    // Faz a requisicao HTTP pra API
    // Retorna o JSON como string
    private String buscarDadosAPI(String moedaDe, String moedaPara)
            throws IOException, InterruptedException {

        // Monta a URL completa
        String url = montarUrl(moedaDe, moedaPara);
        System.out.println("Fazendo requisicao para: " + url);

        // Cria a requisicao
        HttpRequest requisicao = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        // Envia e pega a resposta
        HttpResponse<String> resposta = cliente.send(requisicao, HttpResponse.BodyHandlers.ofString());

        // Ve se deu certo
        int statusCode = resposta.statusCode();
        System.out.println("Status Code: " + statusCode);

        if (statusCode != 200) {
            throw new RuntimeException(
                "Erro ao consultar API. Status: " + statusCode
            );
        }

        return resposta.body();
    }

    // Junta a URL base com as moedas
    private String montarUrl(String moedaDe, String moedaPara) {
        return URL_BASE + moedaDe + "/" + moedaPara;
    }
}

