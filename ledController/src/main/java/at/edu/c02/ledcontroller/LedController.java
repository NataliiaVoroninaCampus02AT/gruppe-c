package at.edu.c02.ledcontroller;

import java.io.IOException;

public interface LedController {
    void demo() throws IOException;

        void runLight(String color, int rotations) throws Exception;
    }

