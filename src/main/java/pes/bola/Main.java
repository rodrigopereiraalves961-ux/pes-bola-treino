package pes.bola;

/** Corre uma pequena simulação e mostra a posição da bola em cada passo. */
public class Main {

    public static void main(String[] args) {
        Ball b = new Ball(100, 100, 5, 50, 50, 7, 4);
        for (int i = 1; i <= 30; i++) {
            b.step();
            System.out.printf("passo %2d: x=%6.2f  y=%6.2f  vx=%5.1f  vy=%5.1f%n",
                    i, b.getX(), b.getY(), b.getVx(), b.getVy());
        }
    }
}
