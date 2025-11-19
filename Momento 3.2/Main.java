
// Interfaz simple para probar el ascensor según el análisis del PDF.//
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Edificio edificio = new Edificio(10);
        Ascensor asc = edificio.getAscensor();
        int pisoBloqueado = edificio.getPisoFueraDeServicio();

        while (true) {

            System.out.println("\n======= ASCENSOR DISPONIBLE =======");
            System.out.println("Piso fuera de servicio al azar: " + pisoBloqueado);
            System.out.println("Ascensor en piso actual: " + asc.getPisoActual());
            System.out.println("-----------------------------------");
            System.out.println("1. Llamar ascensor");
            System.out.println("2. Activar emergencia");
            System.out.println("3. Desactivar emergencia");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            int op = sc.nextInt();

            if (op == 0) {
                System.out.println(" Saliendo del sistema...");
                break;
            }

            switch (op) {

                case 1:
                    System.out.print("¿Desde qué piso se llama? (1-10): ");
                    int pisoLlamada = sc.nextInt();

                    if (pisoLlamada < 1 || pisoLlamada > 10) {
                        System.out.println(" Error: Piso inválido.");
                        continue;
                    }

                    if (asc.isEmergenciaActiva()) {
                        System.out.println(" El ascensor está en EMERGENCIA. No responde llamadas.");
                        continue;
                    }

                    boolean bloqueado1 = (pisoLlamada == pisoBloqueado);
                    asc.atenderLlamada(pisoLlamada, bloqueado1);

                    if (bloqueado1)
                        continue;

                    if (asc.isEmergenciaActiva()) {
                        System.out.println("El ascensor está en EMERGENCIA. Nadie puede entrar.");
                        continue;
                    }

                    System.out.println("Presiona ENTER para que el usuario ENTRE...");
                    sc.nextLine();
                    sc.nextLine();

                    asc.getLuz().encender();
                    asc.getPuerta().cerrar();

                    System.out.print("¿A qué piso desea ir el usuario? (1-10): ");
                    int destino = sc.nextInt();

                    if (destino < 1 || destino > 10) {
                        System.out.println("Piso inválido.");
                        asc.getLuz().apagar();
                        asc.getPuerta().abrir();
                        continue;
                    }

                    boolean bloquearDestino = (destino == pisoBloqueado);

                    asc.irAPiso(destino, bloquearDestino);

                    System.out.println("Presiona ENTER para que el usuario SALGA...");
                    sc.nextLine();
                    sc.nextLine();

                    asc.getLuz().apagar();
                    asc.getPuerta().cerrar();
                    break;

                case 2:
                    asc.activarEmergencia();
                    break;

                case 3:
                    asc.desactivarEmergencia();
                    break;

            }

        }
    }
}
