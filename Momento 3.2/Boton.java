/**
 * Representa un botón básico con estado encendido/apagado.
 */
public class Boton {

    private final String nombre;
    private boolean encendido;

    public Boton(String nombre) {
        this.nombre = nombre;
        this.encendido = false;
    }

    public void presionar() {
        encendido = true;
        System.out.println("🔘 Botón presionado: " + nombre);
    }

    public void apagar() {
        encendido = false;
    }

    public boolean isEncendido() {
        return encendido;
    }

    public String getNombre() {
        return nombre;
    }
}
