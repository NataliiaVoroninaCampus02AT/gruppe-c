package at.edu.c02.ledcontroller;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;

/**
 * This class handles the actual logic
 */
public class LedControllerImpl implements LedController {
    private final ApiService apiService;

    public LedControllerImpl(ApiService apiService)
    {
        this.apiService = apiService;
    }

    @Override
    public void demo() throws IOException
    {
        // Call `getLights`, the response is a json object in the form `{ "lights": [ { ... }, { ... } ] }`
        JSONArray lights = getGroupLeds();
        // read the first json object of the lights array
        JSONObject response = apiService.getLights();
        System.out.println(response.toString(4));
        JSONArray lights = response.getJSONArray("lights");
        JSONObject firstLight = lights.getJSONObject(0);

        System.out.println("First light id is: " + firstLight.getInt("id"));
        System.out.println("First light color is: " + firstLight.getString("color"));
    }

    @Override
    public JSONArray getGroupLeds() throws IOException {
        JSONObject response = apiService.getLights();
        return response.getJSONArray("lights");
    public void groupStatus() throws IOException
    {
        JSONObject response = apiService.getLights();
        JSONArray lights = response.getJSONArray("lights");

        for (int i = 0; i < lights.length(); i++)
        {
            printStatus(lights.getJSONObject(i));
        }
    }

    @Override
    public void status(int id) throws IOException
    {
        JSONObject response = apiService.getLights();
        JSONArray lights = response.getJSONArray("lights");

        for (int i = 0; i < lights.length(); i++)
        {
            JSONObject light = lights.getJSONObject(i);

            if (light.getInt("id") == id)
            {
                printStatus(light);
                return;
            }
        }

        System.out.println("LED not found.");
    }

    private void printStatus(JSONObject light)
    {
        String status = light.getBoolean("on") ? "on" : "off";

        System.out.println("LED " + light.getInt("id")
                + " is currently " + status
                + ". Color: " + light.getString("color") + ".");
    }
}
