package pes.bola;

/**
 * Bola que se move dentro de uma caixa retangular e ressalta nas paredes.
 * A caixa vai de (0, 0) a (width, height); o eixo y cresce para baixo.
 */
public class Ball {

    private final double width;
    private final double height;
    private final double radius;
    private double x;
    private double y;
    private double vx;
    private double vy;

    /**
     * Cria uma bola.
     * @param width largura da caixa
     * @param height altura da caixa
     * @param radius raio da bola
     * @param x posição inicial do centro (x)
     * @param y posição inicial do centro (y)
     * @param vx velocidade horizontal (unidades por passo)
     * @param vy velocidade vertical (unidades por passo)
     * @throws IllegalArgumentException se a bola não couber inicialmente na caixa
     */
    public Ball(double width, double height, double radius,
                double x, double y, double vx, double vy) {
        if (radius <= 0 || x - radius < 0 || x + radius > width
                || y - radius < 0 || y + radius > height) {
            throw new IllegalArgumentException("A bola tem de começar dentro da caixa");
        }
        this.width = width;
        this.height = height;
        this.radius = radius;
        this.x = x;
        this.y = y;
        this.vx = vx;
        this.vy = vy;
    }

    /** Avança a simulação um passo, ressaltando nas paredes. */
    public void step() {
        x += vx;
        y += vy;

        double minX = radius;
        double maxX = width - radius;
        double minY = radius;
        double maxY = height - radius;

        if (x < minX) {
            x = 2 * minX - x;
            vx = -vx;
        } else if (x > maxX) {
            x = 2 * maxX - x;
            vx = -vx;
        }

        if (y < minY) {
            y = 2 * minY - y;
            vy = -vy;
        } else if (y > maxY) {
            y = 2 * height - y;
            vy = -vy;
        }
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public double getVx() { return vx; }
    public double getVy() { return vy; }
    public double getRadius() { return radius; }
}
