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
public class EstrategiaAnalisisTemperatura implements EstrategiaAnalisis {
    @Override
    public Alerta analizar(Sensor sensor) {
        if (!"temperatura".equals(sensor.getTipo())) return null;
        
        double valor = sensor.getValor();
        if (valor > 80.0) {
            return new Alerta(sensor.getId(), 
                "TEMPERATURA CRITICA: " + valor + "°C en " + sensor.getUbicacion(), 
                NivelAlerta.CRITICO, new Date());
        } else if (valor > 60.0) {
            return new Alerta(sensor.getId(),
                " Temperatura alta: " + valor + "°C en " + sensor.getUbicacion(),
                NivelAlerta.ADVERTENCIA, new Date());
        }
        return null;
    }
}
