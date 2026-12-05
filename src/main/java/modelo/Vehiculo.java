
package modelo;

import java.util.ArrayList;

/**
 *
 * @author juang
 */
public class Vehiculo {
   

    private String placa;
    private double capacidad;
    private String estado; // 
    private ArrayList<Paquete> paquetes;

    public Vehiculo(String placa, double capacidad) {
        this.placa = placa;
        this.capacidad = capacidad;
        this.estado = "DISPONIBLE";
        this.paquetes = new ArrayList<>();
    }

    public String getPlaca() {
        return placa;
    }

    public double getCapacidad() {
        return capacidad;
    }

    public String getEstado() {
        return estado;
    }

    public ArrayList<Paquete> getPaquetes() {
        return paquetes;
    }

    public boolean estaDisponible() {
        return estado.equals("DISPONIBLE");
    }

    public boolean estaEnTaller() {
        return estado.equals("EN TALLER");
    }
    public void enviarATaller() {
        estado = "EN TALLER";
        paquetes.clear();
    }
    public double getCargaActual() {
        double suma = 0;
        for (Paquete p : paquetes) {
            suma += p.getPeso();
        }
        return suma;
    }
    public double getCapacidadLibre() {
        return capacidad - getCargaActual();
    }
    public boolean cabe(Paquete p) {
        return p.getPeso() <= getCapacidadLibre();
    }
    public void agregarPaquete(Paquete p) {
        paquetes.add(p);
    }
    public boolean tieneGuia(String guia) {
        for (Paquete p : paquetes) {
            if (p.getGuia().equalsIgnoreCase(guia)) {
                return true;
            }
        }
        return false;
    }
}

