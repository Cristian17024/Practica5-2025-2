import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class Visualizador {
    private static Canvas canvas = Canvas.getCanvas();

    public static void carta(Carta carta, Posicion p) {
        int anchoCarta = 80;
        int altoCarta = 120;

        // Fondo blanco y borde negro con esquinas redondeadas
        Shape rect = new RoundRectangle2D.Double(p.getX(), p.getY(), anchoCarta, altoCarta, 20, 20);
        canvas.draw(carta, "white", rect);
        canvas.draw(carta, "black", rect);

        // Determinar el color según el palo
        String color = (carta.getPalo() == Carta.Palo.CORAZONES || carta.getPalo() == Carta.Palo.DIAMANTES)
                ? "red" : "black";

        // Valor en esquinas
        canvas.setForegroundColor(color);
        canvas.getGraphics().drawString(getValorRepresentacion(carta), p.getX() + 5, p.getY() + 15);
        canvas.getGraphics().drawString(getValorRepresentacion(carta), p.getX() + anchoCarta - 15, p.getY() + altoCarta - 5);

        // Dibujar símbolos en el centro según valor
        dibujarPaloCentral(carta, p, anchoCarta, altoCarta, color);
    }

    private static String getValorRepresentacion(Carta carta) {
        switch (carta.getValor()) {
            case 1: return "A";
            case 11: return "J";
            case 12: return "Q";
            case 13: return "K";
            default: return String.valueOf(carta.getValor());
        }
    }

    private static String getPaloRepresentacion(Carta.Palo palo) {
        switch (palo) {
            case CORAZONES: return "♥";
            case DIAMANTES: return "♦";
            case TREBOLES: return "♣";
            case PICAS: return "♠";
            default: return "";
        }
    }

    private static void dibujarPaloCentral(Carta carta, Posicion p, int ancho, int alto, String color) {
        String palo = getPaloRepresentacion(carta.getPalo());
        Graphics g = canvas.getGraphics();
        g.setColor(color.equals("red") ? Color.RED : Color.BLACK);

        int valor = carta.getValor();
        int centerX = p.getX() + ancho / 2;
        int centerY = p.getY() + alto / 2;

        switch (valor) {
            case 1:
                g.drawString(palo, centerX - 5, centerY);
                break;
            case 2:
                g.drawString(palo, centerX - 5, centerY - 20);
                g.drawString(palo, centerX - 5, centerY + 20);
                break;
            case 3:
                g.drawString(palo, centerX - 5, centerY - 20);
                g.drawString(palo, centerX - 5, centerY);
                g.drawString(palo, centerX - 5, centerY + 20);
                break;
            case 4:
                g.drawString(palo, centerX - 15, centerY - 20);
                g.drawString(palo, centerX + 5, centerY - 20);
                g.drawString(palo, centerX - 15, centerY + 20);
                g.drawString(palo, centerX + 5, centerY + 20);
                break;
            case 5:
                g.drawString(palo, centerX - 15, centerY - 20);
                g.drawString(palo, centerX + 5, centerY - 20);
                g.drawString(palo, centerX - 5, centerY);
                g.drawString(palo, centerX - 15, centerY + 20);
                g.drawString(palo, centerX + 5, centerY + 20);
                break;
            default:
                g.drawString("?", centerX, centerY);
                break;
        }
    }
}
