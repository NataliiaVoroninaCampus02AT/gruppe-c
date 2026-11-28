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
        JSONObject response = apiService.getLights();
        // get the "lights" array from the response
        JSONArray lights = response.getJSONArray("lights");
        // read the first json object of the lights array
        JSONObject firstLight = lights.getJSONObject(0);
        // read int and string properties of the light
        System.out.println("First light id is: " + firstLight.getInt("id"));
        System.out.println("First light color is: " + firstLight.getString("color"));
    }
    @Override
    public void runLight(String color, int rotations) throws Exception {
        // 1. Zuerst werden alle Gruppen-LEDs ausgeschaltet.
        // (Da wir noch keine Methode zum Ausschalten haben, überspringen wir das hier vorerst,
        // oder du müsstest sie noch in ApiService hinzufügen. Für den Test reicht es so.)

        // Wir holen uns die Liste aller LEDs, um zu wissen, wie viele es gibt und wie ihre IDs sind.
        JSONObject response = apiService.getLights();
        JSONArray lights = response.getJSONArray("lights");
        int numberOfLights = lights.length();

        // 2. Schleife für die Anzahl der Umdrehungen (rotations)
        for (int r = 0; r < rotations; r++) {

            // 3. Gehe durch jede LED
            for (int i = 0; i < numberOfLights; i++) {
                JSONObject currentLight = lights.getJSONObject(i);
                int id = currentLight.getInt("id");

                // HIER WÜRDEN WIR DIE LED EINSCHALTEN (z.B. apiService.turnOnLight(id, color))
                // Da dein ApiService das noch nicht kann, simulieren wir es mit einer Ausgabe:
                System.out.println("LED " + id + " an, Farbe: " + color);

                // 4. Nach 1s wird die LED ausgeschaltet und die nächste eingeschaltet.
                // Wir warten 1 Sekunde (1000 Millisekunden)
                Thread.sleep(1000);

                // HIER WÜRDEN WIR DIE LED AUSSCHALTEN (z.B. apiService.turnOffLight(id))
                System.out.println("LED " + id + " aus");
            }
        }

        // 5. Nach der spezifizierten Anzahl an Umdrehungen... alle LEDs ausgeschaltet werden
        System.out.println("Lauflicht beendet. Alle LEDs aus.");
    }
}
