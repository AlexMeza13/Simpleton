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
public class Alerta {

    private String idSensor;
    private String mensaje;
    private NivelAlerta nivel;
    private Date fechaHora;

    public Alerta(String idSensor, String mensaje, NivelAlerta nivel, Date fechaHora) {
        this.idSensor = idSensor;
        this.mensaje = mensaje;
        this.nivel = nivel;
        this.fechaHora = fechaHora;
    }

    // Getters
    public String getIdSensor() {
        return idSensor;
    }

    public String getMensaje() {
        return mensaje;
    }

    public NivelAlerta getNivel() {
        return nivel;
    }

    public Date getFechaHora() {
        return fechaHora;
    }
}
