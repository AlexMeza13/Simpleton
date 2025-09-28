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

public class EstrategiaAnalisisHumedad implements EstrategiaAnalisis {
    @Override
    public Alerta analizar(Sensor sensor) {
        if (!"humedad".equals(sensor.getTipo())) return null;
        
        double valor = sensor.getValor();
        if (valor > 80) {
            return new Alerta(sensor.getId(),
                "HUMEDAD CRITICA: " + valor + "% en " + sensor.getUbicacion(),
                NivelAlerta.CRITICO, new Date());
        } else if (valor > 60) {
            return new Alerta(sensor.getId(),
                "Humedad alta: " + valor + "% en " + sensor.getUbicacion(),
                NivelAlerta.ADVERTENCIA, new Date());
        }
        return null;
    }
}
