public class Personaje {
    private String nombre;
    private String secreto;
    private Integer agilidad;
    private Integer resistencia;
    private Integer sigilo;
    private boolean poderCurar;

    public Personaje(String nombre, String secreto, Integer agilidad, Integer resistencia, Integer sigilo, boolean poderCurar) {
        this.nombre = nombre;
        this.secreto = secreto;
        this.agilidad = agilidad;
        this.resistencia = resistencia;
        this.sigilo = sigilo;
        this.poderCurar = poderCurar;
    }

    public String getNombre() {
        return nombre;
    }

    protected String getSecreto() {
        return secreto;
    }

    public Integer getAgilidad() {
        return agilidad;
    }

    public Integer getResistencia() {
        return resistencia;
    }

    public Integer getSigilo() {
        return sigilo;
    }

    public boolean poderCurar() {
        return poderCurar;
    }

    public void actuar() {
        System.out.println(nombre + " realiza una acción x");
    }
}