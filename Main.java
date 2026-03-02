// Classe principal do conversor
// Aqui comeca tudo, o programa inicia por aqui
public class Main {

    public static void main(String[] args) {
        // Ve se o usuario passou --test como argumento
        if (args.length > 0 && args[0].equals("--test")) {
            rodarTestes();
        } else {
            rodarMenu();
        }
    }

    // Inicia o menu interativo
    private static void rodarMenu() {
        Menu menu = new Menu();
        menu.iniciar();
    }

    // Roda uns testes basicos pra ver se ta funcionando
    private static void rodarTestes() {
        System.out.println("=== Conversor de Moedas - Testes ===");
        System.out.println("Rodando testes basicos...\n");

        System.out.println("Moedas aceitas: " + ValidadorMoeda.listarMoedasAceitas());
        System.out.println();

        ServicoMoeda servico = new ServicoMoeda();

        // Teste 1: pegar taxa USD para BRL
        testarTaxa(servico, "USD", "BRL");

        System.out.println("\n" + "=".repeat(60) + "\n");

        // Teste 2: pegar info completa BRL para USD
        testarInfoCompleta(servico, "BRL", "USD");

        System.out.println("\n" + "=".repeat(60) + "\n");

        // Teste 3: converter um valor
        testarConversao(servico, "USD", "BRL", 100.0);

        System.out.println("\n" + "=".repeat(60) + "\n");

        // Teste 4: tentar usar moeda invalida
        testarMoedaInvalida(servico, "EUR", "BRL");

        System.out.println("\n=== Testes finalizados ===\n");
    }

    // Testa se consegue pegar a taxa
    private static void testarTaxa(ServicoMoeda servico, String de, String para) {
        try {
            System.out.println("TESTE: Pegando taxa de conversao");
            System.out.println("Moedas: " + de + " -> " + para);

            double taxa = servico.buscarTaxa(de, para);

            System.out.println("OK - Taxa: " + taxa);
            System.out.println("  (1 " + de + " = " + taxa + " " + para + ")");

        } catch (Exception e) {
            System.err.println("ERRO: " + e.getMessage());
        }
    }

    // Testa pegar todos os dados da API
    private static void testarInfoCompleta(ServicoMoeda servico, String de, String para) {
        try {
            System.out.println("TESTE: Pegando informacoes completas");
            System.out.println("Moedas: " + de + " -> " + para);

            RespostaCambio resposta = servico.buscarInformacoes(de, para);

            System.out.println("OK - Dados recebidos:");
            System.out.println("  - Status: " + resposta.getResultado());
            System.out.println("  - De: " + resposta.getMoedaBase());
            System.out.println("  - Para: " + resposta.getMoedaDestino());
            System.out.println("  - Taxa: " + resposta.getTaxa());
            System.out.println("  - Ultima atualizacao: " + resposta.getDataAtualizacao());
            System.out.println("  - Sucesso? " + (resposta.foiSucesso() ? "Sim" : "Nao"));

        } catch (Exception e) {
            System.err.println("ERRO: " + e.getMessage());
        }
    }

    // Testa fazer uma conversao de valor
    private static void testarConversao(ServicoMoeda servico, String de,
                                        String para, double valor) {
        try {
            System.out.println("TESTE: Conversao de valor");
            System.out.println("Convertendo " + valor + " " + de + " para " + para);

            double taxa = servico.buscarTaxa(de, para);
            double resultado = Conversor.converter(valor, taxa);

            System.out.println("OK - Conversao feita:");
            System.out.println(Conversor.formatarResultado(
                valor, de, resultado, para, taxa
            ));

        } catch (Exception e) {
            System.err.println("ERRO: " + e.getMessage());
        }
    }

    // Testa se bloqueia moeda invalida
    private static void testarMoedaInvalida(ServicoMoeda servico, String de, String para) {
        try {
            System.out.println("TESTE: Tentando usar moeda invalida");
            System.out.println("Moedas: " + de + " -> " + para);
            System.out.println("(Esse teste deve dar erro de proposito)");

            double taxa = servico.buscarTaxa(de, para);

            System.out.println("ERRO: Deveria ter bloqueado!");

        } catch (IllegalArgumentException e) {
            System.out.println("OK - Bloqueou corretamente!");
            System.out.println("  Mensagem: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("ERRO inesperado: " + e.getMessage());
        }
    }
}
