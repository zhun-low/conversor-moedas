import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;

// Classe que pega o JSON e transforma em dados que a gente usa
public class AnalisadorJson {

    // Pega o JSON e transforma em um objeto RespostaCambio
    public static RespostaCambio analisar(String json) {
        try {
            // Transforma a string JSON em algo que da pra navegar
            JsonElement elemento = com.google.gson.JsonParser.parseString(json);

            // Pega o objeto raiz do JSON
            JsonObject objetoJson = elemento.getAsJsonObject();

            // Pega cada campo do JSON
            String resultado = pegarTexto(objetoJson, "result");
            String moedaBase = pegarTexto(objetoJson, "base_code");
            String moedaDestino = pegarTexto(objetoJson, "target_code");
            double taxa = pegarNumero(objetoJson, "conversion_rate");
            String dataAtualizacao = pegarTexto(objetoJson, "time_last_update_utc");

            // Cria o objeto com os dados
            return new RespostaCambio(resultado, moedaBase, moedaDestino, taxa, dataAtualizacao);

        } catch (JsonSyntaxException e) {
            throw new IllegalStateException("JSON invalido: " + e.getMessage(), e);
        }
    }

    // Pega so a taxa de conversao do JSON
    public static double extrairTaxa(String json) {
        JsonElement elemento = com.google.gson.JsonParser.parseString(json);
        JsonObject objetoJson = elemento.getAsJsonObject();
        return pegarNumero(objetoJson, "conversion_rate");
    }

    // Pega um campo de texto do JSON
    private static String pegarTexto(JsonObject objetoJson, String nomeCampo) {
        // Ve se o campo existe
        if (!objetoJson.has(nomeCampo)) {
            throw new IllegalStateException(
                "Campo '" + nomeCampo + "' nao encontrado no JSON"
            );
        }

        JsonElement campo = objetoJson.get(nomeCampo);

        // Ve se o campo nao ta vazio
        if (campo == null || campo.isJsonNull()) {
            throw new IllegalStateException(
                "Campo '" + nomeCampo + "' esta vazio"
            );
        }

        return campo.getAsString();
    }

    // Pega um campo numerico do JSON
    private static double pegarNumero(JsonObject objetoJson, String nomeCampo) {
        // Ve se o campo existe
        if (!objetoJson.has(nomeCampo)) {
            throw new IllegalStateException(
                "Campo '" + nomeCampo + "' nao encontrado no JSON"
            );
        }

        JsonElement campo = objetoJson.get(nomeCampo);

        // Ve se o campo nao ta vazio
        if (campo == null || campo.isJsonNull()) {
            throw new IllegalStateException(
                "Campo '" + nomeCampo + "' esta vazio"
            );
        }

        return campo.getAsDouble();
    }
}

