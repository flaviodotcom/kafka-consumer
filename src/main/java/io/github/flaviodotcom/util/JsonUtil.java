package io.github.flaviodotcom.util;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializer;
import com.google.gson.Strictness;
import com.google.gson.reflect.TypeToken;

import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class JsonUtil {

    public static String getValue(Map<String, Object> message, String key) {
        String value = (String) message.get(key);
        if (value != null && !value.isEmpty()) {
            return value;
        }
        return key.equals("time") ? "0" : "";
    }

    public static Map<String, Object> parseJsonToMap(String message) {
        Gson gson = new GsonBuilder()
                .setStrictness(Strictness.LENIENT)
                .enableComplexMapKeySerialization()
                .registerTypeAdapter(Map.class,
                        (JsonDeserializer<Map<String, Object>>) (json, typeOfT, context) -> new Gson().fromJson(json, typeOfT))
                .create();

        if (message.contains("\"details\":")) {
            message = formatDetailsInJson(message);
        }

        return gson.fromJson(
                message, new TypeToken<Map<String, Object>>() {
                }.getType());
    }

    /**
     * Formata o valor do campo "details" para um JSON.
     * <p>
     * de:      "details": {campo1=valor1, campo2=valor2}
     * <p>
     * para:    "details": {"campo1":"valor1", "campo2":"valor2"}.
     *
     * @param message String a ser formatada.
     * @return message completa com o value de details em formato JSON.
     */
    private static String formatDetailsInJson(String message) {
        String regex = "\"details\":\\s*(\\{.*?})";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(message);

        if (matcher.find()) {
            String detailsBody = matcher.group(1);

            detailsBody = detailsBody
                    .replaceAll("(?<=[{,])\\s*([a-zA-Z0-9_]+)\\s*=\\s*([^,}]+)", "$1:$2")
                    .replaceAll("(?<=[{,])\\s*([a-zA-Z0-9_]+)\\s*:", "\"$1\":")
                    .replaceAll("(?<=:)([^,}]+)(?=[,}])", "\"$1\"")
                    .replaceAll("\"{2,}", "\"")
                    .replaceAll(",\\s*([}\\]])", "$1");

            message = message.replace(matcher.group(0), "\"details\": " + detailsBody);
        }

        return message;
    }
}
