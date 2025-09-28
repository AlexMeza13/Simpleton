/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uabc.inc.m141;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author alexm
 */
public class RegistradorLogs implements ObservadorAlerta {
    private List<String> logs = new ArrayList<>();
    
    @Override
    public void actualizar(Alerta alerta) {
        String logEntry = String.format("[%s] %s - %s", 
            new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(alerta.getFechaHora()),
            alerta.getNivel(),
            alerta.getMensaje());
        
        logs.add(logEntry);
        System.out.println("REGISTRANDO LOG - " + logEntry);
    }
    
    @Override
    public String obtenerTipoObservador() {
        return "RegistradorLogs";
    }
    
    public List<String> obtenerLogs() {
        return new ArrayList<>(logs);
    }
}
