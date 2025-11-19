public class Piso {
    private final int numero;
    private boolean fueraDeServicio = false;

    public Piso(int numero) {
        this.numero = numero;
    }

    public int getNumero() {
        return numero;
    }

    public boolean isFueraDeServicio() {
        return fueraDeServicio;
    }

    public void setFueraDeServicio(boolean fuera) {
        this.fueraDeServicio = fuera;
        System.out.println(fuera ? "🚫 Piso " + numero + " marcado como FUERA DE SERVICIO" : "✔ Piso " + numero + " habilitado");
    }
}