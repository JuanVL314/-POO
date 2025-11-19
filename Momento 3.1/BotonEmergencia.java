public class BotonEmergencia extends Boton {
    public BotonEmergencia() {
        super("EMERGENCIA");
    }

    @Override
    public void presionar() {
        super.presionar();
        System.out.println("BOTON DE EMERGENCIA activado!");
    }
}