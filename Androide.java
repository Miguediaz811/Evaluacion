public class Androide extends Personaje {
    public Androide(String nombre, String secreto, Integer agilidad, Integer resistencia, Integer sigilo, boolean poderCurar) {
        super(nombre, secreto, agilidad, resistencia, sigilo, poderCurar);
    }

    @Override
    public void actuar() {
        System.out.println(getNombre() + " analiza al enemigo con precisión (" + getSigilo() + ") y lanza un ataque energético");
    }
}
