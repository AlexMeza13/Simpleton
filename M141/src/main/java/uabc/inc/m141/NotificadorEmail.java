/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uabc.inc.m141;

/**
 *
 * @author alexm
 */
public class NotificadorEmail implements ObservadorAlerta {
    @Override
    public void actualizar(Alerta alerta) {
        String prefijo = "";
        switch (alerta.getNivel()) {
            case CRITICO: prefijo = "CRITICO - "; break;
            case ADVERTENCIA: prefijo = "ADVERTENCIA - "; break;
            case INFORMATIVO: prefijo = "INFORMATIVO - "; break;
        }
        System.out.println("ENVIANDO EMAIL - " + prefijo + alerta.getMensaje());
    }
    
    @Override
    public String obtenerTipoObservador() {
        return "NotificadorEmail";
    }
}

