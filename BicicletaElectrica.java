package urbanbike;

public class BicicletaElectrica extends Bicicleta {
    private double capacidadBateria; // en Ah
    private double nivelCargaActualPorcentaje;
    private int potenciaMotorWatts;
    private boolean asistenciaPedaleo;
    private double velocidadMaximaKmH;
    private boolean gpsIntegrado;
    private boolean bluetoothDisponible;

    // Constructor
    public BicicletaElectrica(String marca, String modelo, double pesoKg, String tipoCuadro, int tamanoRuedaPulgadas, String numeroSerie, String idInternoSistema, double capacidadBateria, int potenciaMotorWatts, double velocidadMaximaKmH) {
        super(marca, modelo, pesoKg, tipoCuadro, tamanoRuedaPulgadas, numeroSerie, idInternoSistema);
        this.capacidadBateria = capacidadBateria;
        this.nivelCargaActualPorcentaje = 100.0; // inicia completamente cargada
        this.potenciaMotorWatts = potenciaMotorWatts;
        this.asistenciaPedaleo = true;
        this.velocidadMaximaKmH = velocidadMaximaKmH;
        this.gpsIntegrado = true;
        this.bluetoothDisponible = true;
    }

    // Implementación del metodo abstracto
    @Override
    public void mostrarEstado() {
        System.out.println("BICICLETA ELÉCTRICA");
        System.out.println("Marca: " + getMarca());
        System.out.println("Modelo: " + getModelo());
        System.out.println("Nº Serie: " + getNumeroSerie());
        System.out.println("Estado: " + getEstadoActual());
        System.out.println("Carga Bateria: " + nivelCargaActualPorcentaje + "%");
        System.out.println("Autonomia restante: " + calcularAutonomiaRestanteKm() + " km");
    }

    // Metodo específico de la subclase
    public double calcularAutonomiaRestanteKm() {
        // Fórmula simplificada: 1% de carga = 1 km de autonomía
        return nivelCargaActualPorcentaje;
    }

    // Getters y Setters específicos
    public double getCapacidadBateria() { return capacidadBateria; }
    public void setCapacidadBateria(double capacidadBateria) { this.capacidadBateria = capacidadBateria; }

    public double getNivelCargaActualPorcentaje() { return nivelCargaActualPorcentaje; }
    public void setNivelCargaActualPorcentaje(double nivelCargaActualPorcentaje) {
        this.nivelCargaActualPorcentaje = nivelCargaActualPorcentaje;
    }

    public int getPotenciaMotorWatts() { return potenciaMotorWatts; }
    public void setPotenciaMotorWatts(int potenciaMotorWatts) { this.potenciaMotorWatts = potenciaMotorWatts; }

    public boolean isAsistenciaPedaleo() { return asistenciaPedaleo; }
    public void setAsistenciaPedaleo(boolean asistenciaPedaleo) { this.asistenciaPedaleo = asistenciaPedaleo; }

    public double getVelocidadMaximaKmH() { return velocidadMaximaKmH; }
    public void setVelocidadMaximaKmH(double velocidadMaximaKmH) { this.velocidadMaximaKmH = velocidadMaximaKmH; }

    public boolean isGpsIntegrado() { return gpsIntegrado; }
    public void setGpsIntegrado(boolean gpsIntegrado) { this.gpsIntegrado = gpsIntegrado; }

    public boolean isBluetoothDisponible() { return bluetoothDisponible; }
    public void setBluetoothDisponible(boolean bluetoothDisponible) { this.bluetoothDisponible = bluetoothDisponible; }
}
