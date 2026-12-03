public class Personaje {
    private String nombre;
    private int puntosVida;
    private int poderAtaque;

    public Personaje(String nombre, int puntosVida, int poderAtaque) {
        this.nombre = nombre;
        this.puntosVida = Math.max(0, puntosVida);
        this.poderAtaque = Math.max(0, poderAtaque);
    }

    public String getNombre() {
        return nombre;
    }

    public int getPuntosVida() {
        return puntosVida;
    }

    public boolean estaDerrotado() {
        return puntosVida <= 0;
    }

    public void atacar(Personaje oponente) {
        if (oponente == null) {
            return;
        }
        if (this.estaDerrotado()) {
            System.out.println("[" + nombre + "] Está derrotado y no puede atacar.");
            return;
        }
        if (oponente.estaDerrotado()) {
            System.out.println("[" + nombre + "] Intenta atacar a " + oponente.getNombre() + ", pero ya está derrotado.");
            return;
        }
        System.out.println("[" + nombre + "] Ataca a " + oponente.getNombre() + " con poder " + poderAtaque + ".");
        oponente.recibirDanio(poderAtaque);
    }

    public void recibirDanio(int cantidad) {
        if (this.estaDerrotado()) {
            System.out.println("[" + nombre + "] Ya tiene 0 PV y no puede recibir más daño.");
            return;
        }
        int danioReal = Math.max(0, cantidad);
        puntosVida = Math.max(0, puntosVida - danioReal);
        System.out.println("[" + nombre + "] Recibe " + danioReal + " de daño. PV restantes: " + puntosVida);
        if (puntosVida == 0) {
            System.out.println("[" + nombre + "] Ha sido derrotado.");
        }
    }
}