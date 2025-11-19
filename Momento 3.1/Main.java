import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Edificio edificio = new Edificio(10);
        Ascensor asc = edificio.getAscensor();

        System.out.println("🏗  Simulador de Ascensor - Sistema Completo");
        System.out.println("Ascensor inicial en piso " + asc.getPisoActual());

        mainLoop:
        while (true) {

            System.out.println("\n========== MENU PRINCIPAL ==========");
            System.out.println("1) Llamar ascensor desde un piso");
            System.out.println("2) Dentro del ascensor: seleccionar piso");
            System.out.println("3) Presionar botón ABRIR puertas (manual)");
            System.out.println("4) Presionar botón CERRAR puertas (manual)");
            System.out.println("5) Presionar EMERGENCIA");
            System.out.println("6) Desactivar EMERGENCIA");
            System.out.println("7) Marcar piso fuera de servicio");
            System.out.println("8) Habilitar piso");
            System.out.println("9) Mostrar estado del ascensor");
            System.out.println("0) Salir");
            System.out.print("Elige una opción: ");
            int opcion = readInt(sc);

            switch (opcion) {
                case 0:
                    System.out.println("👋 Saliendo...");
                    break mainLoop;

                case 1: // Llamar desde piso
                    System.out.print("¿Desde qué piso llamas? (1-" + edificio.getTotalPisos() + "): ");
                    int pisoLlamada = readInt(sc);
                    if (!validarPiso(pisoLlamada, edificio)) break;
                    System.out.println("El usuario presiona el botón de piso " + pisoLlamada);
                    asc.llamarDesdePiso(pisoLlamada);

                    // Espera a que usuario presione ENTER para subir
                    System.out.println("Presiona ENTER cuando el usuario haya subido al ascensor...");
                    waitEnter(sc);
                    boolean pudoEntrar = asc.intentarEntrarPersona();
                    if (!pudoEntrar) { System.out.println("Usuario no pudo subir por capacidad."); }
                    break;

                case 2: // seleccionar piso desde dentro
                    System.out.print("¿A qué piso desea ir? (1-" + edificio.getTotalPisos() + "): ");
                    int destino = readInt(sc);
                    if (!validarPiso(destino, edificio)) break;
                    System.out.println("Usuario presiona botón interno del piso " + destino);
                    asc.presionarBotonInterno(destino);
                    asc.moverA(destino);

                    // abrir y esperar que baje
                    System.out.println("Presiona ENTER cuando el usuario haya bajado...");
                    waitEnter(sc);
                    asc.personaSale();
                    break;

                case 3:
                    System.out.println("Presionando botón ABRIR puertas...");
                    asc.abrirPuertaManualmente();
                    break;

                case 4:
                    System.out.println("Presionando botón CERRAR puertas...");
                    asc.cerrarPuertaManualmente();
                    break;

                case 5:
                    System.out.println("Presionando EMERGENCIA...");
                    asc.presionarEmergencia();
                    break;

                case 6:
                    System.out.println("Desactivando emergencia...");
                    asc.desactivarEmergencia();
                    break;

                case 7:
                    System.out.print("¿Qué piso desea marcar como fuera de servicio? ");
                    int pisoFS = readInt(sc);
                    if (!validarPiso(pisoFS, edificio)) break;
                    edificio.getPiso(pisoFS).setFueraDeServicio(true);
                    asc.marcarPisoFueraServicio(pisoFS);
                    break;

                case 8:
                    System.out.print("¿Qué piso desea habilitar? ");
                    int pisoH = readInt(sc);
                    if (!validarPiso(pisoH, edificio)) break;
                    edificio.getPiso(pisoH).setFueraDeServicio(false);
                    asc.habilitarPiso(pisoH);
                    break;

                case 9:
                    mostrarEstado(asc, edificio);
                    break;

                default:
                    System.out.println("⚠ Opción inválida.");
            }
        }

        sc.close();
    }

    // Utilidades
    private static int readInt(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.print("Por favor ingresa un número válido: ");
            sc.next();
        }
        return sc.nextInt();
    }

    private static void waitEnter(Scanner sc) {
        try {
            sc.nextLine(); // consumir resto de linea si existe
            sc.nextLine(); // esperar ENTER
        } catch (Exception e) {
            // ignore
        }
    }

    private static boolean validarPiso(int piso, Edificio edificio) {
        if (piso < 1 || piso > edificio.getTotalPisos()) {
            System.out.println("❌ Piso inválido. Solo hay pisos del 1 al " + edificio.getTotalPisos());
            return false;
        }
        return true;
    }

    private static void mostrarEstado(Ascensor asc, Edificio edificio) {
        System.out.println("\n--- Estado del ascensor ---");
        System.out.println("Piso actual: " + asc.getPisoActual());
        System.out.println("Personas dentro: " + asc.getPersonas());
        System.out.println("Emergencia: " + (asc.enEmergencia() ? "ACTIVA" : "NO"));
        System.out.println("Total de pisos: " + edificio.getTotalPisos());
        System.out.println("---------------------------");
    }
}