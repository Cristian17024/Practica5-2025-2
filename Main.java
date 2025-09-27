public class Main {
    public static void main(String[] args) {
        Square square = new Square();
        square.changeColor("blue");
        square.makeVisible();
        Circle circle = new Circle();
        circle.changeColor("red");
        circle.makeVisible();
        Person person = new Person();
        person.changeColor("green");
        person.makeVisible();

        Carta carta1 = new Carta(3, Carta.Palo.CORAZONES);
        Carta carta2 = new Carta(5, Carta.Palo.DIAMANTES);

        Visualizador.carta(carta1, new Posicion(20, 40));
        Visualizador.carta(carta2, new Posicion(120, 40));
    }
}
