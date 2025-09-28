/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uabc.inc.m141;

/**
 *
 * @author alexm
 */
public class NotificadorDashboard implements ObservadorAlerta {
    @Override
    public void actualizar(Alerta alerta) {
        System.out.println("ACTUALIZANDO DASHBOARD - " + alerta.getMensaje());
    }
    
    @Override
    public String obtenerTipoObservador() {
        return "NotificadorDashboard";
    }
}
