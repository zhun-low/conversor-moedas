// Classe que faz as contas de conversao
public class Conversor {

    // Converte um valor usando a taxa
    // Basicamente multiplica o valor pela taxa
    public static double converter(double valor, double taxa) {
        if (valor < 0) {
            throw new IllegalArgumentException("O valor nao pode ser negativo");
        }

        if (taxa <= 0) {
            throw new IllegalArgumentException("Taxa invalida");
        }

        return valor * taxa;
    }

    // Formata um numero com 2 casas decimais
    public static String formatarMoeda(double valor) {
        return String.format("%.2f", valor);
    }

    // Monta uma mensagem bonitinha com o resultado
    public static String formatarResultado(double valor, String moedaDe,
                                           double resultado, String moedaPara, double taxa) {
        StringBuilder texto = new StringBuilder();
        texto.append("\n");
        texto.append("=".repeat(60)).append("\n");
        texto.append("   RESULTADO DA CONVERSAO\n");
        texto.append("=".repeat(60)).append("\n");
        texto.append(String.format("   %s %s = %s %s\n",
                  formatarMoeda(valor), moedaDe,
                  formatarMoeda(resultado), moedaPara));
        texto.append("-".repeat(60)).append("\n");
        texto.append(String.format("   Taxa de conversao: 1 %s = %.4f %s\n",
                  moedaDe, taxa, moedaPara));
        texto.append("=".repeat(60)).append("\n");
        return texto.toString();
    }
}

