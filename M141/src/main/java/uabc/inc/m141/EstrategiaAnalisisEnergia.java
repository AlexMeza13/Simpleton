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
public class EstrategiaAnalisisEnergia implements EstrategiaAnalisis {
    private static final double UMBRAL_ENERGIA = 1000.0;
    
    @Override
    public Alerta analizar(Sensor sensor) {
        if (!"energia".equals(sensor.getTipo())) return null;
        
        double valor = sensor.getValor();
        if (valor > UMBRAL_ENERGIA) {
            return new Alerta(sensor.getId(),
                "ALTO CONSUMO ENERGETICO: " + valor + " kW en " + sensor.getUbicacion(),
                NivelAlerta.ADVERTENCIA, new Date());
        }
        return null;
    }
}
