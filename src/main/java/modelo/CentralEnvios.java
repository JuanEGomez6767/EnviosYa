package modelo;

import java.util.ArrayList;

/**
 * Clase contenedora del sistema: implemente aqui la logica.
 * Use ArrayList para guardar los objetos. Cree en el paquete modelo las demas clases que necesite.
 * NO cambie el nombre ni los parametros de estos metodos: el controlador los usa tal cual.
 */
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
        if (esVacio(guia)) {
            return "ERROR: la guia es obligatoria.";
        }
        if (esVacio(destino)) {
            return "ERROR: el destino es obligatorio.";
        }
        if (existeGuia(guia)) {
            return "ERROR: la guia " + guia.trim() + " ya existe.";
        }
        if (peso <= 0) {
            return "ERROR: el peso debe ser mayor que cero.";
        }

        Paquete paquete = new Paquete(guia.trim(), destino.trim(), peso);
        Vehiculo elegido = elegirVehiculo(paquete);

        if (elegido == null) {
            pendientes.add(paquete);
            return "Paquete " + paquete.getGuia() + " no cabe en ningun vehiculo: queda pendiente.";
        }
        elegido.agregarPaquete(paquete);
        return "Paquete " + paquete.getGuia() + " asignado al vehiculo " + elegido.getPlaca()
                + ". Capacidad libre: " + elegido.getCapacidadLibre() + " kg.";
    }

    // RF3. Enviar vehiculo a taller - boton "Enviar a taller"
    public String enviarATaller(String placa) {
        if (esVacio(placa)) {
            return "ERROR: la placa es obligatoria.";
        }
        Vehiculo taller = buscarVehiculo(placa);
        if (taller == null) {
            return "ERROR: no existe un vehiculo con la placa " + placa.trim() + ".";
        }
        if (taller.estaEnTaller()) {
            return "ERROR: el vehiculo " + taller.getPlaca() + " ya esta en taller.";
        }
        ArrayList<Paquete> porRedistribuir = new ArrayList<>(taller.getPaquetes());
        taller.enviarATaller();

        int redistribuidos = 0;
        int quedaronPendientes = 0;
        String texto = "Vehiculo " + taller.getPlaca() + " enviado a taller.\n";

        for (Paquete p : porRedistribuir) {
            Vehiculo destino = elegirVehiculo(p);
            if (destino == null) {
                pendientes.add(p);
                quedaronPendientes++;
                texto += "  " + p.getGuia() + " -> pendiente\n";
            } else {
                destino.agregarPaquete(p);
                redistribuidos++;
                texto += "  " + p.getGuia() + " -> " + destino.getPlaca() + "\n";
            }
        }

        texto += "Redistribuidos: " + redistribuidos + " | Pendientes: " + quedaronPendientes;
        return texto;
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

    private boolean existeGuia(String guia) {
        for (Vehiculo v : vehiculos) {
            if (v.tieneGuia(guia.trim())) {
                return true;
            }
        }
        for (Paquete p : pendientes) {
            if (p.getGuia().equalsIgnoreCase(guia.trim())) {
                return true;
            }
        }
        return false;
    }
    private Vehiculo elegirVehiculo(Paquete p) {
        Vehiculo elegido = null;
        for (Vehiculo v : vehiculos) {
            if (v.estaDisponible() && v.cabe(p)) {
                if (elegido == null || v.getCapacidadLibre() > elegido.getCapacidadLibre()) {
                    elegido = v;
                }
            }
        }
        return elegido;
    }
}
