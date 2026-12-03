public class Main {
    public static void main(String[] args) {
        Personaje guerrero = new Personaje("Aldric", 60, 25);
        Personaje mago = new Personaje("Lyra", 45, 20);

        guerrero.atacar(mago);
        mago.atacar(guerrero);
        guerrero.atacar(mago);
        mago.atacar(guerrero); // Lyra ya está derrotada
        mago.recibirDanio(15); // Validación: ya derrotada
    }
}