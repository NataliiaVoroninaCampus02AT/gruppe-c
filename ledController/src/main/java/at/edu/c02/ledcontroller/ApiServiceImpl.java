package at.edu.c02.ledcontroller;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

/**
 * This class should handle all HTTP communication with the server.
 * Each method here should correspond to an API call, accept the correct parameters and return the response.
 * Do not implement any other logic here - the ApiService will be mocked to unit test the logic without needing a server.
 */
public class ApiServiceImpl implements ApiService {

    private JSONObject performApiRequest(String urlString) throws IOException {
        URL url = new URL(urlString);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");
        connection.setRequestProperty("X-LED-Group-Key", "Todo");

        BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
        StringBuilder sb = new StringBuilder();

        int character;
        while ((character = reader.read()) != -1) {
            sb.append((char) character);
        }
        reader.close();

        return new JSONObject(sb.toString());
    }

    @Override
    public JSONObject getLights() throws IOException {
        String url = "https://campus02-led-server.vercel.app/api/rest/getLights";
        return performApiRequest(url);
    }

    @Override
    public JSONObject getLight(String id) throws IOException {

        String url = "https://campus02-led-server.vercel.app/api/rest/getLight/" + id;
        return performApiRequest(url);
    }
}
