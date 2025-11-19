public class Boton {
    private final String etiqueta;
    private boolean encendido;

    public Boton(String etiqueta) {
        this.etiqueta = etiqueta;
        this.encendido = false;
    }

    public void presionar() {
        encendido = true;
        System.out.println("🔘 " + etiqueta + " presionado.");
    }

    public void apagar() {
        encendido = false;
        System.out.println("⚪ " + etiqueta + " apagado.");
    }

    public boolean isEncendido() {
        return encendido;
    }

    public String getEtiqueta() {
        return etiqueta;
    }
}