public class Namekuseijin extends Personaje {
    public Namekuseijin(String nombre, String secreto, Integer agilidad, Integer resistencia, Integer sigilo, boolean poderCurar) {
        super(nombre, secreto, agilidad, resistencia, sigilo, poderCurar);
    }

    @Override
    public void actuar() {
        String accion = getNombre() + " extiende sus brazos para atacar desde lejos";
        if (poderCurar()) {
            accion += " y usa su habilidad curativa";
        }
        System.out.println(accion);
    }
}
