/**
 * Representa un piso del edificio.
 * Cada piso tiene un botón de llamada.
 */
public class Piso {

    private final int numero;
    private final Boton botonLlamada;
    private boolean fueraDeServicio = false;

    public Piso(int numero) {
        this.numero = numero;
        this.botonLlamada = new Boton("Llamar Piso " + numero);
    }

    public int getNumero() {
        return numero;
    }

    public Boton getBotonLlamada() {
        return botonLlamada;
    }

    public boolean isFueraDeServicio() {
        return fueraDeServicio;
    }

    public void setFueraDeServicio(boolean estado) {
        fueraDeServicio = estado;
        if (estado)
            System.out.println("⚠ Piso " + numero + " marcado como FUERA DE SERVICIO.");
        else
            System.out.println("✔ Piso " + numero + " habilitado.");
    }
}
