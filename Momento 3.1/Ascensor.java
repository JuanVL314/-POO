import java.util.HashSet;
import java.util.Set;

public class Ascensor {

    private final int totalPisos;
    private int pisoActual = 1;
    private final Puerta puerta = new Puerta();
    private final LuzInterna luz = new LuzInterna();
    private final Boton[] botonesInternos; // index 1..totalPisos
    private final Boton botonAbrir = new Boton("ABRIR PUERTA");
    private final Boton botonCerrar = new Boton("CERRAR PUERTA");
    private final BotonEmergencia botonEmergencia = new BotonEmergencia();
    private final int MAX_PERSONAS = 6;
    private int personas = 0;
    private boolean emergencia = false;
    private final Set<Integer> pisosFueraServicio = new HashSet<>();

    public Ascensor(int totalPisos) {
        this.totalPisos = totalPisos;
        botonesInternos = new Boton[totalPisos + 1];
        for (int i = 1; i <= totalPisos; i++) {
            botonesInternos[i] = new Boton("BOTON PISO " + i);
        }
    }

    // Estado público
    public int getPisoActual() {
        return pisoActual;
    }

    public boolean enEmergencia() {
        return emergencia;
    }

    public int getPersonas() {
        return personas;
    }

    // Manage pisos fuera de servicio
    public void marcarPisoFueraServicio(int piso) {
        if (validarRango(piso)) {
            pisosFueraServicio.add(piso);
            System.out.println("🚫 Piso " + piso + " ahora fuera de servicio.");
        }
    }

    public void habilitarPiso(int piso) {
        if (pisosFueraServicio.remove(piso)) {
            System.out.println("✔ Piso " + piso + " habilitado.");
        } else {
            System.out.println("ℹ Piso " + piso + " ya estaba habilitado.");
        }
    }

    // Emergency
    public void presionarEmergencia() {
        botonEmergencia.presionar();
        emergencia = true;
        puerta.abrir();
        System.out.println("🚨 EMERGENCIA: Ascensor detenido y puertas abiertas.");
    }

    public void desactivarEmergencia() {
        if (emergencia) {
            emergencia = false;
            botonEmergencia.apagar();
            System.out.println("🔵 Emergencia desactivada. Ascensor puede operar.");
        } else {
            System.out.println("ℹ Emergencia no estaba activada.");
        }
    }

    // Buttons open/close
    public void presionarAbrir() {
        botonAbrir.presionar();
        puerta.abrir();
    }

    public void presionarCerrar() {
        botonCerrar.presionar();
        puerta.cerrar();
    }

    // Capacity
    public boolean intentarEntrarPersona() {
        if (personas >= MAX_PERSONAS) {
            System.out.println("❌ Capacidad máxima alcanzada (" + MAX_PERSONAS + "). No puede entrar más gente.");
            return false;
        }
        personas++;
        System.out.println("👤 Persona entró. Personas en ascensor: " + personas);
        return true;
    }

    public void personaSale() {
        if (personas > 0) {
            personas--;
            System.out.println("🚶 Persona salió. Personas en ascensor: " + personas);
        } else {
            System.out.println("ℹ No hay personas para salir.");
        }
    }

    // Llamar desde piso - el ascensor irá al pisoUsuario (si está habilitado)
    public void llamarDesdePiso(int pisoUsuario) {
        if (!validarRango(pisoUsuario)) {
            System.out.println("❌ Piso inválido. Solo hay del 1 al " + totalPisos);
            return;
        }
        if (pisosFueraServicio.contains(pisoUsuario)) {
            System.out.println("⚠ Piso " + pisoUsuario + " está fuera de servicio. No se puede llamar al ascensor aquí.");
            return;
        }
        if (emergencia) {
            System.out.println("🚨 No se puede responder la llamada: emergencia activada.");
            return;
        }

        System.out.println("\n📣 Llamada desde el piso " + pisoUsuario + ". Ascensor en piso " + pisoActual);
        moverConAnimacion(pisoUsuario);
        puerta.abrir();
        luz.encender();
    }

    // Usuario presiona botón interno
    public void presionarBotonInterno(int destino) {
        if (!validarRango(destino)) {
            System.out.println("❌ Piso inválido (1-" + totalPisos + ")");
            return;
        }
        if (pisosFueraServicio.contains(destino)) {
            System.out.println("⚠ Piso " + destino + " está fuera de servicio. Selección inválida.");
            return;
        }
        botonesInternos[destino].presionar();
    }

    // Mover a destino (desde dentro)
    public void moverA(int destino) {
        if (!validarRango(destino)) {
            System.out.println("❌ Piso inválido.");
            return;
        }
        if (pisosFueraServicio.contains(destino)) {
            System.out.println("⚠ No se puede ir al piso " + destino + ": fuera de servicio.");
            return;
        }
        if (emergencia) {
            System.out.println("🚨 No se mueve: emergencia activa.");
            return;
        }

        // cerrar puertas antes de mover
        if (puerta.isAbierta()) {
            puerta.cerrar();
        }

        // Animación y movimiento
        System.out.println("\n▶ El ascensor se dirige al piso " + destino);
        moverConAnimacion(destino);

        // Al llegar: apagar botón, abrir puertas, ding
        botonesInternos[destino].apagar();
        sonarDing();
        puerta.abrir();
        luz.encender();
    }

    // Internal helpers
    private boolean validarRango(int piso) {
        return piso >= 1 && piso <= totalPisos;
    }

    private void moverConAnimacion(int destino) {
        if (pisoActual == destino) {
            System.out.println("ℹ El ascensor ya está en el piso " + destino);
            return;
        }

        if (pisoActual < destino) {
            System.out.println("⬆ Subiendo...");
            for (int p = pisoActual + 1; p <= destino; p++) {
                esperar(500);
                pisoActual = p;
                System.out.println("   Piso " + pisoActual);
            }
        } else {
            System.out.println("⬇ Bajando...");
            for (int p = pisoActual - 1; p >= destino; p--) {
                esperar(500);
                pisoActual = p;
                System.out.println("   Piso " + pisoActual);
            }
        }
        System.out.println("🏁 Ascensor en piso " + pisoActual);
    }

    private void sonarDing() {
        System.out.println("🔔 Ding! Llegada.");
    }

    private void esperar(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    // Abrir/Cerrar/Estado accesibles desde Main
    public void abrirPuertaManualmente() { presionarAbrir(); }
    public void cerrarPuertaManualmente() { presionarCerrar();}
}