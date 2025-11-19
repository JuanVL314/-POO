
/**
 * Contiene los pisos y el ascensor.
 */
import java.util.Random;

public class Edificio {

    private final Piso[] pisos;
    private final Ascensor ascensor;
    private final int pisoFueraServicio;

    public Edificio(int totalPisos) {
        pisos = new Piso[totalPisos + 1];
        for (int i = 1; i <= totalPisos; i++) {
            pisos[i] = new Piso(i);
        }

        ascensor = new Ascensor(totalPisos);

        Random r = new Random();
        pisoFueraServicio = r.nextInt(totalPisos) + 1;

        pisos[pisoFueraServicio].setFueraDeServicio(true);

        System.out.println("🚫 Piso " + pisoFueraServicio +
                           " ha sido seleccionado ALEATORIAMENTE como FUERA DE SERVICIO.");
    }

    public Piso getPiso(int n) {
        return pisos[n];
    }

    public Ascensor getAscensor() {
        return ascensor;
    }

    public int getPisoFueraDeServicio() {
        return pisoFueraServicio;
    }
}
