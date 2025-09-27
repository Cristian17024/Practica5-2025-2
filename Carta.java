public class Carta {
    public enum Palo {
        CORAZONES,
        DIAMANTES,
        TREBOLES,
        PICAS
    }
    private int valor;
    private Palo palo;

    public Carta(int valor, Palo palo) {
        this.valor = valor;
        this.palo = palo;
    }

    public String toString() {
        String valorRepresentacion;
        switch (valor) {
            case 1:
                valorRepresentacion = "A";
                break;
            case 11:
                valorRepresentacion = "J";
                break;
            case 12:
                valorRepresentacion = "Q";
                break;
            case 13:
                valorRepresentacion = "K";
                break;
            default:
                valorRepresentacion = String.valueOf(valor);
        }
        return valorRepresentacion + " de " + palo;
    }
    public int getValor() {
        return valor;
    }
    public Palo getPalo() {
        return palo;
    }

}