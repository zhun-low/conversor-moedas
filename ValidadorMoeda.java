import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

// Classe que valida se as moedas sao aceitas
// So aceita 6 moedas especificas
public class ValidadorMoeda {

    // Lista das moedas que o programa aceita
    private static final Set<String> MOEDAS_ACEITAS = new HashSet<>(
        Arrays.asList("ARS", "BOB", "BRL", "CLP", "COP", "USD")
    );

    // Ve se uma moeda ta na lista de aceitas
    public static boolean estaPermitida(String moeda) {
        if (moeda == null || moeda.trim().isEmpty()) {
            return false;
        }
        return MOEDAS_ACEITAS.contains(moeda.toUpperCase());
    }

    // Valida se as duas moedas sao aceitas
    // Se nao for, da erro
    public static void validar(String moedaDe, String moedaPara) {
        if (!estaPermitida(moedaDe)) {
            throw new IllegalArgumentException(
                "Moeda de origem invalida: " + moedaDe +
                ". Moedas aceitas: " + listarMoedasAceitas()
            );
        }

        if (!estaPermitida(moedaPara)) {
            throw new IllegalArgumentException(
                "Moeda de destino invalida: " + moedaPara +
                ". Moedas aceitas: " + listarMoedasAceitas()
            );
        }
    }

    // Retorna uma string com as moedas aceitas
    public static String listarMoedasAceitas() {
        return String.join(", ", MOEDAS_ACEITAS);
    }

    // Retorna o conjunto de moedas aceitas
    public static Set<String> getMoedas() {
        return new HashSet<>(MOEDAS_ACEITAS);
    }
}

