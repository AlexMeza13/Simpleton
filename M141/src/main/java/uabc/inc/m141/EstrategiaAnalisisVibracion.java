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
public class EstrategiaAnalisisVibracion implements EstrategiaAnalisis {
    @Override
    public Alerta analizar(Sensor sensor) {
        if (!"vibracion".equals(sensor.getTipo())) return null;
        
        double valor = sensor.getValor();
        if (valor > 5.0) {
            return new Alerta(sensor.getId(),
                "VIBRACION PELIGROSA: " + valor + " m/s² en " + sensor.getUbicacion(),
                NivelAlerta.CRITICO, new Date());
        } else if (valor > 3.0) {
            return new Alerta(sensor.getId(),
                "Vibracion elevada: " + valor + " m/s² en " + sensor.getUbicacion(),
                NivelAlerta.ADVERTENCIA, new Date());
        }
        return null;
    }
}
