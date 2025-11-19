/**
 * Representa el ascensor según lo descrito en los PDFs.
 * Tiene puertas, botones internos, botón de emergencia,
 * capacidad máxima, movimiento entre pisos, etc.
 */
public class Ascensor {

    private int pisoActual;
    private final int pisoMaximo;
    private final Puerta puerta;
    private final BotonEmergencia botonEmergencia;
    private final Boton[] botonesInternos;
    private final LuzInterna luzInterna;
    private boolean emergenciaActiva = false;

    public Ascensor(int pisoMaximo) {
        this.pisoMaximo = pisoMaximo;
        this.pisoActual = 1;

        puerta = new Puerta();
        botonEmergencia = new BotonEmergencia();
        luzInterna = new LuzInterna();

        botonesInternos = new Boton[pisoMaximo + 1];
        for (int i = 1; i <= pisoMaximo; i++) {
            botonesInternos[i] = new Boton("Piso " + i);
        }
    }

    // GETTERS nuevos
    public boolean isEmergenciaActiva() { return emergenciaActiva; }
    public int getPisoActual() { return pisoActual; }

    public void activarEmergencia() {
        emergenciaActiva = true;
        botonEmergencia.presionar();
        puerta.abrir();
        System.out.println("🚨 El ascensor ha sido detenido por emergencia.");
    }

    public void desactivarEmergencia() {
        if (emergenciaActiva) {
            emergenciaActiva = false;
            System.out.println("🔵 Emergencia desactivada. El ascensor puede operar.");
        }
    }

    public void atenderLlamada(int piso, boolean fueraServicio) {

        if (fueraServicio) {
            System.out.println("❌ No se puede atender. El piso " + piso + " está FUERA DE SERVICIO.");
            return;
        }

        if (!validar(piso)) {
            System.out.println("❌ Ese piso no existe.");
            return;
        }

        if (emergenciaActiva) {
            System.out.println("🚨 No responde llamadas por EMERGENCIA.");
            return;
        }

        System.out.println("📣 Llamada desde piso " + piso);
        moverA(piso);
        puerta.abrir();
    }

    public void irAPiso(int destino, boolean fueraServicio) {

        if (fueraServicio) {
            System.out.println("❌ No se puede ir al piso " + destino + " porque está FUERA DE SERVICIO.");
            puerta.abrir();
            return;
        }

        if (!validar(destino)) {
            System.out.println("❌ Piso inválido.");
            puerta.abrir();
            return;
        }

        if (emergenciaActiva) {
            System.out.println("🚨 No se mueve por EMERGENCIA.");
            return;
        }

        puerta.cerrar();
        botonesInternos[destino].presionar();
        moverA(destino);
        botonesInternos[destino].apagar();
        puerta.abrir();
    }

    private boolean validar(int piso) {
        return piso >= 1 && piso <= pisoMaximo;
    }

    private void moverA(int destino) {
        if (destino == pisoActual) return;

        if (destino > pisoActual) {
            System.out.println("⬆ Subiendo...");
            for (int p = pisoActual + 1; p <= destino; p++) {
                esperar();
                pisoActual = p;
                System.out.println("Piso actual: " + p);
            }
        } else {
            System.out.println("⬇ Bajando...");
            for (int p = pisoActual - 1; p >= destino; p--) {
                esperar();
                pisoActual = p;
                System.out.println("Piso actual: " + p);
            }
        }

        System.out.println("🔔 Ding! Llegó al piso " + pisoActual);
    }

    private void esperar() {
        try { Thread.sleep(400); } catch (Exception ignored) {}
    }

    public Puerta getPuerta() { return puerta; }
    public LuzInterna getLuz() { return luzInterna; }
}
