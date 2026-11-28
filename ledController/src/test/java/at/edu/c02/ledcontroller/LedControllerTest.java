package at.edu.c02.ledcontroller;

import org.junit.Test;

import static org.mockito.Mockito.*;

public class LedControllerTest {

    @Test
    public void testTurnOffAllLeds() throws Exception {

        ApiService apiService = mock(ApiService.class);

        LedController controller = new LedControllerImpl(apiService);

        controller.turnOffAllLeds();

        verify(apiService).setLight("13", false, "#fff");
        verify(apiService).setLight("14", false, "#fff");
    }
}