import java.util.List;

public class Juego {


    public static void main(String[] args) {

        Mazo mazo = new Mazo();
        System.out.println("Mazo inicial:");
        System.out.println(mazo.obtenerCartasDisponibles());

        mazo.barajar();
        System.out.println("Mazo barajado:");
        System.out.println(mazo.obtenerCartasDisponibles());

        Jugador jugador1 = new Jugador("Jugadrr1");
        Jugador jugador2 = new Jugador("Jugadrr2");

        List<Carta> cartasJugador1 = mazo.repartirCartas(5);
        List<Carta> cartasJugador2 = mazo.repartirCartas(5);

        jugador1.recibirCartas(cartasJugador1);
        jugador2.recibirCartas(cartasJugador2);

        System.out.println("Cartas de Jugadrr1:");
        System.out.println(jugador1.informacionJugador());

        System.out.println("Cartas de Jugadrr2:");
        System.out.println(jugador2.informacionJugador());

        System.out.println("Cartas restantes en el mazo:");
        System.out.println(mazo.obtenerCartasDisponibles());

        Carta cartaDevuelta = cartasJugador1.get(0);
        mazo.devolverCarta(cartaDevuelta);
        jugador1.descartarCarta(cartaDevuelta);
        System.out.println("Jugadrr1 devuelve una carta: " + cartaDevuelta);

        System.out.println("Cartas de Jugadrr1 después:");
        System.out.println(jugador1.informacionJugador());

        System.out.println("Cartas restantes en el mazo después de devolver la carta:");
        System.out.println(mazo.obtenerCartasDisponibles());
    }
}
