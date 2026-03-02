import java.util.Scanner;

// Classe que cuida do menu
// Mostra as opcoes pro usuario e le o que ele digita
public class Menu {

    private ServicoMoeda servico;
    private Scanner entrada;

    public Menu() {
        this.servico = new ServicoMoeda();
        this.entrada = new Scanner(System.in);
    }

    // Comeca o programa com o menu
    public void iniciar() {
        mostrarBoasVindas();

        boolean continuar = true;

        while (continuar) {
            mostrarOpcoes();

            try {
                int opcao = lerOpcao();

                if (opcao == 7) {
                    continuar = false;
                    mostrarDespedida();
                } else if (opcao >= 1 && opcao <= 6) {
                    fazerConversao(opcao);
                } else {
                    System.out.println("\nOpcao invalida! Digite um numero de 1 a 7.\n");
                }

            } catch (Exception e) {
                System.out.println("\nErro: " + e.getMessage() + "\n");
                entrada.nextLine(); // limpa o que ficou no buffer
            }

            pausar();
        }

        entrada.close();
    }

    // Mostra mensagem inicial
    private void mostrarBoasVindas() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("   CONVERSOR DE MOEDAS");
        System.out.println("=".repeat(60));
        System.out.println("   Bem-vindo!");
        System.out.println("   Moedas disponiveis: " + ValidadorMoeda.listarMoedasAceitas());
        System.out.println("=".repeat(60) + "\n");
    }

    // Mostra o menu com as opcoes
    private void mostrarOpcoes() {
        System.out.println("+" + "-".repeat(58) + "+");
        System.out.println("|  MENU DE OPCOES" + " ".repeat(42) + "|");
        System.out.println("+" + "-".repeat(58) + "+");
        System.out.println("|  1 - USD para BRL (Dolar para Real)                     |");
        System.out.println("|  2 - BRL para USD (Real para Dolar)                     |");
        System.out.println("|  3 - ARS para USD (Peso Argentino para Dolar)           |");
        System.out.println("|  4 - USD para COP (Dolar para Peso Colombiano)          |");
        System.out.println("|  5 - CLP para BRL (Peso Chileno para Real)              |");
        System.out.println("|  6 - BOB para USD (Boliviano para Dolar)                |");
        System.out.println("|  7 - Sair                                                |");
        System.out.println("+" + "-".repeat(58) + "+");
        System.out.print("\nEscolha uma opcao: ");
    }

    // Le o numero que o usuario digitou
    private int lerOpcao() throws Exception {
        try {
            return entrada.nextInt();
        } catch (Exception e) {
            entrada.nextLine();
            throw new Exception("Digite um numero valido");
        }
    }

    // Le o valor que o usuario quer converter
    private double lerValor() throws Exception {
        try {
            return entrada.nextDouble();
        } catch (Exception e) {
            entrada.nextLine();
            throw new Exception("Digite um valor valido");
        }
    }

    // Faz a conversao baseado na opcao escolhida
    private void fazerConversao(int opcao) {
        String moedaDe = "";
        String moedaPara = "";
        String descricao = "";

        // Descobre quais moedas usar baseado na opcao
        switch (opcao) {
            case 1:
                moedaDe = "USD";
                moedaPara = "BRL";
                descricao = "Dolar para Real";
                break;
            case 2:
                moedaDe = "BRL";
                moedaPara = "USD";
                descricao = "Real para Dolar";
                break;
            case 3:
                moedaDe = "ARS";
                moedaPara = "USD";
                descricao = "Peso Argentino para Dolar";
                break;
            case 4:
                moedaDe = "USD";
                moedaPara = "COP";
                descricao = "Dolar para Peso Colombiano";
                break;
            case 5:
                moedaDe = "CLP";
                moedaPara = "BRL";
                descricao = "Peso Chileno para Real";
                break;
            case 6:
                moedaDe = "BOB";
                moedaPara = "USD";
                descricao = "Boliviano para Dolar";
                break;
        }

        System.out.println("\n" + "=".repeat(60));
        System.out.println("   " + descricao);
        System.out.println("=".repeat(60));

        try {
            // Pede o valor pro usuario
            System.out.print("\nDigite o valor que quer converter: ");
            double valor = lerValor();

            // Valida se o valor ta ok
            if (valor < 0) {
                System.out.println("\nErro: O valor nao pode ser negativo!");
                return;
            }

            if (valor == 0) {
                System.out.println("\nVoce digitou zero. O resultado vai ser zero.");
            }

            // Busca a taxa de conversao na API
            System.out.println("\nBuscando taxa de cambio...");
            double taxa = servico.buscarTaxa(moedaDe, moedaPara);

            // Faz a conversao
            double resultado = Conversor.converter(valor, taxa);

            // Mostra o resultado
            String mensagem = Conversor.formatarResultado(
                valor, moedaDe, resultado, moedaPara, taxa
            );
            System.out.println(mensagem);

        } catch (IllegalArgumentException e) {
            System.out.println("\nErro na validacao: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("\nErro ao fazer conversao: " + e.getMessage());
        }
    }

    // Mostra mensagem de tchau
    private void mostrarDespedida() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("   Obrigado por usar o Conversor de Moedas!");
        System.out.println("   Ate logo!");
        System.out.println("=".repeat(60) + "\n");
    }

    // Espera o usuario apertar enter
    private void pausar() {
        if (entrada.hasNextLine()) {
            entrada.nextLine();
        }
    }
}

