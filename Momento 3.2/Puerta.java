/**
 * Representa la puerta del ascensor (abre/cierra).
 */
public class Puerta {

    private boolean abierta = false;

    public void abrir() {
        if (!abierta) {
            abierta = true;
            System.out.println("🚪 Puertas ABIERTAS");
        }
    }

    public void cerrar() {
        if (abierta) {
            abierta = false;
            System.out.println("🚪 Puertas CERRADAS");
        }
    }

    public boolean isAbierta() {
        return abierta;
    }
}
