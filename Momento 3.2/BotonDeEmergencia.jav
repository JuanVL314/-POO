/**
 * Botón de emergencia que detiene el ascensor.
 */
public class BotonEmergencia extends Boton {

    public BotonEmergencia() {
        super("EMERGENCIA");
    }

    @Override
    public void presionar() {
        super.presionar();
        System.out.println("🚨 EMERGENCIA ACTIVADA");
    }
}
