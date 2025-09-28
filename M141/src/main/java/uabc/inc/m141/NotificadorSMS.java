/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uabc.inc.m141;

/**
 *
 * @author alexm
 */
public class NotificadorSMS implements ObservadorAlerta {
    @Override
    public void actualizar(Alerta alerta) {
        if (alerta.getNivel() == NivelAlerta.CRITICO) {
            System.out.println("ENVIANDO SMS CRITICO - " + alerta.getMensaje());
        }
    }
    
    @Override
    public String obtenerTipoObservador() {
        return "NotificadorSMS";
    }
}
