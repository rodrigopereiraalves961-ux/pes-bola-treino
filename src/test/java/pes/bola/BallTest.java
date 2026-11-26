package pes.bola;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class BallTest {

    @Test
    void moveNoInteriorSemTocarNasParedes() {
        Ball b = new Ball(100, 100, 5, 50, 50, 3, -2);
        b.step();
        assertEquals(53, b.getX(), 1e-9);
        assertEquals(48, b.getY(), 1e-9);
    }

    @Test
    void rejeitaBolaForaDaCaixa() {
        assertThrows(IllegalArgumentException.class,
                () -> new Ball(100, 100, 5, 2, 50, 1, 1));
    }

    // TODO: escrever aqui o teste que reproduz o erro descrito no README
}
