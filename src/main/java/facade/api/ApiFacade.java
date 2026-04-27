package facade.api;

import java.io.IOException;

public class ApiFacade {

    private final HttpRequestHandler httpRequestHandler;
    private final JsonParser jsonParser;

    public ApiFacade() {
        this.httpRequestHandler = new HttpRequestHandler();
        this.jsonParser = new JsonParser();
    }

    public String getAttributeValueFromJson(String urlString, String attributeName)
            throws IllegalArgumentException, IOException {

        String jsonResponse = httpRequestHandler.sendGetRequest(urlString);
        return jsonParser.getAttributeValue(jsonResponse, attributeName);
    }
}