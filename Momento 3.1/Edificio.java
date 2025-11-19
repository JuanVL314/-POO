public class Edificio {
    private final Piso[] pisos;
    private final Ascensor ascensor;

    public Edificio(int totalPisos) {
        pisos = new Piso[totalPisos + 1]; // 1..totalPisos
        for (int i = 1; i <= totalPisos; i++) {
            pisos[i] = new Piso(i);
        }
        ascensor = new Ascensor(totalPisos);
    }

    public Piso getPiso(int numero) {
        if (numero < 1 || numero >= pisos.length) return null;
        return pisos[numero];
    }

    public Ascensor getAscensor() {
        return ascensor;
    }

    public int getTotalPisos() {
        return pisos.length - 1;
    }
}