package at.edu.c02.ledcontroller;

import org.json.JSONObject;

import java.io.IOException;

public interface ApiService {
    JSONObject getLights() throws IOException;
    JSONObject setLed(int id, String color, boolean on) throws IOException;

    JSONObject getLight(String id) throws IOException;
}
