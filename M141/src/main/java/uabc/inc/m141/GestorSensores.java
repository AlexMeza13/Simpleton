/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uabc.inc.m141;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 *
 * @author alexm
 */
public class GestorSensores {

    private static GestorSensores instancia;
    private Map<String, Sensor> sensores;

    private GestorSensores() {
        this.sensores = new ConcurrentHashMap<>();
        System.out.println("Gestor de Sensores inicializado");
    }

    public static GestorSensores obtenerInstancia() {
        if (instancia == null) {
            synchronized (GestorSensores.class) {
                if (instancia == null) {
                    instancia = new GestorSensores();
                }
            }
        }
        return instancia;
    }

    public void registrarSensor(Sensor sensor) {
        sensores.put(sensor.getId(), sensor);
        System.out.println("Sensor registrado: " + sensor.getId() + " en " + sensor.getUbicacion());
    }

    public void actualizarValorSensor(String idSensor, double nuevoValor) {
        Sensor sensor = sensores.get(idSensor);
        if (sensor != null) {
            sensor.setValor(nuevoValor);
            sensor.setUltimaActualizacion(new Date());
            System.out.println("Sensor " + idSensor + " actualizado: " + nuevoValor);

            // Notificar a los observadores
            NotificadorAlertas.obtenerInstancia().verificarYNotificar(sensor);
        } else {
            System.out.println("Sensor no encontrado: " + idSensor);
        }
    }

    public Sensor obtenerSensor(String idSensor) {
        return sensores.get(idSensor);
    }

    public List<Sensor> obtenerSensoresPorTipo(String tipo) {
    List<Sensor> resultado = new ArrayList<>();
    for (Sensor sensor : sensores.values()) {
        if (sensor.getTipo().equalsIgnoreCase(tipo)) {
            resultado.add(sensor);
        }
    }
    return resultado;
}

    public void eliminarSensor(String idSensor) {
        sensores.remove(idSensor);
        System.out.println("Sensor eliminado: " + idSensor);
    }

    public List<Sensor> obtenerTodosSensores() {
        return new ArrayList<>(sensores.values());
    }

    public int obtenerCantidadSensores() {
        return sensores.size();
    }
    
    public void obtenerEstadisticas() {
    Map<String, Integer> conteoPorTipo = new HashMap<>();
    for (Sensor sensor : sensores.values()) {
        conteoPorTipo.put(sensor.getTipo(), 
            conteoPorTipo.getOrDefault(sensor.getTipo(), 0) + 1);
    }
    
    System.out.println("Estadisticas:");
    for (String tipo : conteoPorTipo.keySet()) {
        System.out.println("- " + tipo + ": " + conteoPorTipo.get(tipo));
    }
}

}
