/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uabc.inc.m141;

import java.util.Date;

/**
 *
 * @author alexm
 */


public class EstrategiaAnalisisCalidadAire implements EstrategiaAnalisis {
    @Override
    public Alerta analizar(Sensor sensor) {
        if (!"calidad_aire".equals(sensor.getTipo())) return null;
        
        double valor = sensor.getValor();
        if (valor > 150) {
            return new Alerta(sensor.getId(),
                "CALIDAD DEL AIRE PELIGROSA: " + valor + " AQI en " + sensor.getUbicacion(),
                NivelAlerta.CRITICO, new Date());
        } else if (valor > 100) {
            return new Alerta(sensor.getId(),
                "Calidad del aire moderada: " + valor + " AQI en " + sensor.getUbicacion(),
                NivelAlerta.ADVERTENCIA, new Date());
        }
        return null;
    }
}
