package urbanbike;

import java.time.LocalDate;

public abstract class Bicicleta {
    private String marca;
    private String modelo;
    private double pesoKg;
    private String tipoCuadro;
    private int tamanoRuedaPulgadas;
    private double kilometrajeTotalKm;
    private LocalDate fechaUltimoMantenimiento;
    private boolean necesitaServicio;
    private String estadoActual; // disponible, en uso, en mantenimiento
    private String numeroSerie;
    private String idInternoSistema;
    private LocalDate fechaRegistro;

    // Constructor
    public Bicicleta(String marca, String modelo, double pesoKg, String tipoCuadro, int tamanoRuedaPulgadas, String numeroSerie, String idInternoSistema) {
        this.marca = marca;
        this.modelo = modelo;
        this.pesoKg = pesoKg;
        this.tipoCuadro = tipoCuadro;
        this.tamanoRuedaPulgadas = tamanoRuedaPulgadas;
        this.kilometrajeTotalKm = 0;
        this.fechaUltimoMantenimiento = null;
        this.necesitaServicio = false;
        this.estadoActual = "Disponible";
        this.numeroSerie = numeroSerie;
        this.idInternoSistema = idInternoSistema;
        this.fechaRegistro = LocalDate.now();
    }

    // Metodos abstractos
    public abstract void mostrarEstado();

    // Metodo para registrar mantenimiento
    public void registrarMantenimiento(LocalDate fecha) {
        this.fechaUltimoMantenimiento = fecha;
        this.necesitaServicio = false;
        this.estadoActual = "Disponible";
        System.out.println("Mantenimiento registrado para la bicicleta: " + numeroSerie);
    }

    // Getters y Setters
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public double getPesoKg() { return pesoKg; }
    public void setPesoKg(double pesoKg) { this.pesoKg = pesoKg; }

    public String getTipoCuadro() { return tipoCuadro; }
    public void setTipoCuadro(String tipoCuadro) { this.tipoCuadro = tipoCuadro; }

    public int getTamanoRuedaPulgadas() { return tamanoRuedaPulgadas; }
    public void setTamanoRuedaPulgadas(int tamanoRuedaPulgadas) { this.tamanoRuedaPulgadas = tamanoRuedaPulgadas; }

    public double getKilometrajeTotalKm() { return kilometrajeTotalKm; }
    public void setKilometrajeTotalKm(double kilometrajeTotalKm) { this.kilometrajeTotalKm = kilometrajeTotalKm; }

    public LocalDate getFechaUltimoMantenimiento() { return fechaUltimoMantenimiento; }
    public void setFechaUltimoMantenimiento(LocalDate fechaUltimoMantenimiento) { this.fechaUltimoMantenimiento = fechaUltimoMantenimiento; }

    public boolean isNecesitaServicio() { return necesitaServicio; }
    public void setNecesitaServicio(boolean necesitaServicio) { this.necesitaServicio = necesitaServicio; }

    public String getEstadoActual() { return estadoActual; }
    public void setEstadoActual(String estadoActual) { this.estadoActual = estadoActual; }

    public String getNumeroSerie() { return numeroSerie; }
    public void setNumeroSerie(String numeroSerie) { this.numeroSerie = numeroSerie; }

    public String getIdInternoSistema() { return idInternoSistema; }
    public void setIdInternoSistema(String idInternoSistema) { this.idInternoSistema = idInternoSistema; }

    public LocalDate getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(LocalDate fechaRegistro) { this.fechaRegistro = fechaRegistro; }
}
