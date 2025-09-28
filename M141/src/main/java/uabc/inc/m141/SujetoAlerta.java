/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package uabc.inc.m141;

/**
 *
 * @author alexm
 */
public interface SujetoAlerta {
    void registrarObservador(ObservadorAlerta observador);
    void eliminarObservador(ObservadorAlerta observador);
    void notificarObservadores(Alerta alerta);
}
