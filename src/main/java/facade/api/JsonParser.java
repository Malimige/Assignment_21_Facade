package facade.api;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class JsonParser {

    public String getAttributeValue(String json, String attributeName) {
        try {
            JSONParser parser = new JSONParser();
            Object parsedJson = parser.parse(json);

            Object value = findAttribute(parsedJson, attributeName);

            if (value == null) {
                throw new IllegalArgumentException("Attribute not found: " + attributeName);
            }

            return value.toString();

        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid JSON data");
        }
    }

    private Object findAttribute(Object object, String attributeName) {
        if (object instanceof JSONObject jsonObject) {

            if (jsonObject.containsKey(attributeName)) {
                return jsonObject.get(attributeName);
            }

            for (Object key : jsonObject.keySet()) {
                Object value = findAttribute(jsonObject.get(key), attributeName);

                if (value != null) {
                    return value;
                }
            }
        }

        if (object instanceof JSONArray jsonArray) {
            for (Object item : jsonArray) {
                Object value = findAttribute(item, attributeName);

                if (value != null) {
                    return value;
                }
            }
        }

        return null;
    }
}