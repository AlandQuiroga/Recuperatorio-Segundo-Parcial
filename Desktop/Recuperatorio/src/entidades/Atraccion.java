package entidades;

import java.io.Serializable;

public abstract class Atraccion implements Serializable {
    private static final long serialVersionUID = 1L;

    private int idAtraccion;
    private String nombre;
    private int capacidadMaxima;
    private double costoMantenimiento;
    private int anioInstalacion;
    private Fabricante fabricante;

    public Atraccion() {}

    public Atraccion(int idAtraccion, String nombre, int capacidadMaxima, double costoMantenimiento, int anioInstalacion, Fabricante fabricante) {
        this.idAtraccion = idAtraccion;
        this.nombre = nombre;
        this.capacidadMaxima = capacidadMaxima;
        this.costoMantenimiento = costoMantenimiento;
        this.anioInstalacion = anioInstalacion;
        this.fabricante = fabricante;
    }

    public int getIdAtraccion() { return idAtraccion; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public int getCapacidadMaxima() { return capacidadMaxima; }
    public void setCapacidadMaxima(int capacidadMaxima) { this.capacidadMaxima = capacidadMaxima; }
    public double getCostoMantenimiento() { return costoMantenimiento; }
    public void setCostoMantenimiento(double costoMantenimiento) { this.costoMantenimiento = costoMantenimiento; }
    public int getAnioInstalacion() { return anioInstalacion; }
    public void setAnioInstalacion(int anioInstalacion) { this.anioInstalacion = anioInstalacion; }
    public Fabricante getFabricante() { return fabricante; }
    public void setFabricante(Fabricante fabricante) { this.fabricante = fabricante; }

    @Override
    public String toString() {
        return "ID: " + idAtraccion + " | " + nombre + " | Capacidad: " + capacidadMaxima + " personas | Mantenimiento: $" + costoMantenimiento + " mensual | Año: " + anioInstalacion + " | Fabricante: " + fabricante.getRazonSocial();
    }
}