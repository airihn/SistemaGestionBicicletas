package urbanbike;

public class BicicletaMecanica extends Bicicleta {
    private int numeroVelocidades;
    private String tipoFrenos; // "Disco", "V-Brake", "Cantilever"
    private boolean tienePortaequipaje;

    // Constructor
    public BicicletaMecanica(String marca, String modelo, double pesoKg, String tipoCuadro, int tamanoRuedaPulgadas, String numeroSerie, String idInternoSistema, int numeroVelocidades, String tipoFrenos, boolean tienePortaequipaje) {
        super(marca, modelo, pesoKg, tipoCuadro, tamanoRuedaPulgadas, numeroSerie, idInternoSistema);
        this.numeroVelocidades = numeroVelocidades;
        this.tipoFrenos = tipoFrenos;
        this.tienePortaequipaje = tienePortaequipaje;
    }

    // Implementación del metodo abstracto
    @Override
    public void mostrarEstado() {
        System.out.println("BICICLETA MECANICA");
        System.out.println("Marca: " + getMarca());
        System.out.println("Modelo: " + getModelo());
        System.out.println("Nº Serie: " + getNumeroSerie());
        System.out.println("Estado: " + getEstadoActual());
        System.out.println("Descripción técnica: " + descripcionTecnica());
    }

    public String descripcionTecnica() {
        return "Bicicleta " + getMarca() + " " + getModelo() +
                " con " + numeroVelocidades + " velocidades, " +
                "frenos " + tipoFrenos + " y " +
                (tienePortaequipaje ? "con" : "sin") + " portaequipajes";
    }

    // Getters y Setters
    public int getNumeroVelocidades() { return numeroVelocidades; }
    public void setNumeroVelocidades(int numeroVelocidades) { this.numeroVelocidades = numeroVelocidades; }

    public String getTipoFrenos() { return tipoFrenos; }
    public void setTipoFrenos(String tipoFrenos) { this.tipoFrenos = tipoFrenos; }

    public boolean isTienePortaequipaje() { return tienePortaequipaje; }
    public void setTienePortaequipaje(boolean tienePortaequipaje) { this.tienePortaequipaje = tienePortaequipaje; }
}
