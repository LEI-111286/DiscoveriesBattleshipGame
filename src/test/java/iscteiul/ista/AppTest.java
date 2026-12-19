package iscteiul.ista;

import iscteiul.ista.battleship.Barge;
import iscteiul.ista.battleship.Compass;
import iscteiul.ista.battleship.Fleet;
import iscteiul.ista.battleship.Position;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes unitários (JUnit 6) para a aplicação Discoveries Battleship Game.
 */
public class AppTest {

    /**
     * Verifica que a suíte de testes unitários está configurada corretamente.
     */
    @Test
    void testApp() {
        assertTrue(true);
    }

    /**
     * Verifica que é possível criar uma frota e adicionar uma barca numa posição válida.
     */
    @Test
    void testCreateFleetWithBarge() {
        Fleet fleet = new Fleet();
        Barge barge = new Barge(Compass.NORTH, new Position(0, 0));

        assertTrue(fleet.addShip(barge));
        assertEquals(1, fleet.getShips().size());
    }
}
