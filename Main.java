public class Main {
    public static void main(String[] args) {
        Personaje[] personajes = {
            new Sayayin("Goku", "Entrenó con Whis", 95, 90, 40, false),
            new Namekuseijin("Piccolo", "Fusionado con Kami", 70, 85, 60, true),
            new Androide("Andoide 18", "Modificada por el Dr. Gero", 80, 75, 90, false)
        };

        for (Personaje p : personajes) {
            p.actuar();
        }
    }
}