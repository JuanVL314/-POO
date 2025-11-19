public class Puerta {
    private boolean abierta = false;

    public void abrir() {
        if (!abierta) {
            abierta = true;
            System.out.println("🚪 Puertas ABIERTAS");
        } else {
            System.out.println("🚪 Puertas ya estaban abiertas.");
        }
    }

    public void cerrar() {
        if (abierta) {
            abierta = false;
            System.out.println("🚪 Puertas CERRADAS");
        } else {
            System.out.println("🚪 Puertas ya estaban cerradas.");
        }
    }

    public boolean isAbierta() {
        return abierta;
    }
}