// luz interna del ascensor que se enciende al abrir las puertas.//
public class LuzInterna {

    private boolean encendida = false;

    public void encender() {
        if (!encendida) {
            encendida = true;
            System.out.println(" Luz interna ENCENDIDA.");
        }
    }

    public void apagar() {
        if (encendida) {
            encendida = false;
            System.out.println(" Luz interna APAGADA.");
        }
    }

    public boolean isEncendida() {
        return encendida;
    }
}
