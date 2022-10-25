<<<<<<< HEAD:src/test/BoardControllerTest.java
package test;

import main.gui.BoardController;
=======
import gui.BoardController;
>>>>>>> 65615eba25e06646395bc85fc1a1cc3db73af787:test/BoardControllerTest.java

import java.awt.*;

import static org.junit.jupiter.api.Assertions.*;

class BoardControllerTest {

    @org.junit.jupiter.api.Test
    void testGetPositionCoords() {
        BoardController boardController = new BoardController();
        int [] xArray = {30, 0, -30, 20, 0, -20, 10, 0, -10, 30, 20, 10, -10, -20, -30, 10, 0, -10, 20, 0, -20, 30, 0, -30};
        int [] yArray = {30, 30, 30, 20, 20, 20, 10, 10, 10, 0, 0, 0, 0, 0, 0, -10, -10, -10, -20, -20, -20, -30, -30, -30};

        for (int i=0; i< 24; i++){
            Point point = boardController.getPositionCoords(i);

            //Check if object is not null
            assertNotNull(point);

            //Check if all response for positions are correct per co-ordinates
            assertEquals( xArray[i], (int) point.getX());
            assertEquals( yArray[i], (int) point.getY());
        }

    }
}
