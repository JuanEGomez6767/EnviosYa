package modelo;

import java.util.ArrayList;

public class CentralEnvios {

    private ArrayList<Vehiculo> vehiculos;
    private ArrayList<Paquete> pendientes;

    public CentralEnvios() {
        vehiculos = new ArrayList<>();
        pendientes = new ArrayList<>();
    }

    // RF1. Vehiculos - boton "Registrar vehiculo"
    public String registrarVehiculo(String placa, double capacidad) {
        if (esVacio(placa)) {
            return "ERROR: la placa es obligatoria.";
        }
        if (buscarVehiculo(placa) != null) {
            return "ERROR: ya existe un vehiculo con la placa " + placa.trim() + ".";
        }
        if (capacidad < 100 || capacidad > 2000) {
            return "ERROR: la capacidad debe estar entre 100 y 2000 kg.";
        }

        vehiculos.add(new Vehiculo(placa.trim(), capacidad));
        return "Vehiculo " + placa.trim() + " registrado con capacidad de " + capacidad + " kg.";
    }

    // RF1. Vehiculos - boton "Ver estado"
    public String verEstado() {
        String texto = "";

        if (vehiculos.isEmpty()) {
            texto += "No hay vehiculos registrados.\n";
        }
        for (Vehiculo v : vehiculos) {
            texto += v.getPlaca() + " - " + v.getEstado()
                    + " - carga: " + v.getCargaActual() + "/" + v.getCapacidad() + " kg\n";
            if (v.getPaquetes().isEmpty()) {
                texto += "    (sin paquetes)\n";
            }
            for (Paquete p : v.getPaquetes()) {
                texto += "    " + p + "\n";
            }
        }

        texto += "\nPendientes:\n";
        if (pendientes.isEmpty()) {
            texto += "    (ninguno)\n";
        }
        for (Paquete p : pendientes) {
            texto += "    " + p + "\n";
        }
        return texto;
    }

    // RF2. Registrar paquete - boton "Registrar paquete"
    public String registrarPaquete(String guia, String destino, double peso) {
        return "registrarPaquete: sin implementar";
    }

    // RF3. Enviar vehiculo a taller - boton "Enviar a taller"
    public String enviarATaller(String placa) {
        return "enviarATaller: sin implementar";
    }

    // ---------- Metodos auxiliares (privados) ----------

    private boolean esVacio(String texto) {
        return texto == null || texto.trim().isEmpty();
    }

    private Vehiculo buscarVehiculo(String placa) {
        for (Vehiculo v : vehiculos) {
            if (v.getPlaca().equalsIgnoreCase(placa.trim())) {
                return v;
            }
        }
        return null;
    }
}