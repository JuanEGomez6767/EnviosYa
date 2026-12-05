/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author juang
 */
public class Paquete {
    private String guia;
    private String destino;
    private double peso;

    public Paquete(String guia, String destino, double peso) {
        this.guia = guia;
        this.destino = destino;
        this.peso = peso;
    }

    public String getGuia() {
        return guia;
    }

    public String getDestino() {
        return destino;
    }

    public double getPeso() {
        return peso;
    }

    @Override
    public String toString() {
        return guia + " -> " + destino + " (" + peso + " kg)";
    }
}

