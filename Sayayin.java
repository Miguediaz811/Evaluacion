public class Sayayin extends Personaje {
    public Sayayin(String nombre, String secreto, Integer agilidad, Integer resistencia, Integer sigilo, boolean poderCurar) {
        super(nombre, secreto, agilidad, resistencia, sigilo, poderCurar);
    }

    @Override
    public void actuar() {
        String accion = getNombre() + " se transforma en Super Saiyajin y lanza un Kamehameha con poder (" + getAgilidad() + ")";
        System.out.println(accion);
    }
}
