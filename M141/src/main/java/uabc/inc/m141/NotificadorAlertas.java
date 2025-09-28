/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uabc.inc.m141;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author alexm
 */
public class NotificadorAlertas implements SujetoAlerta {

    private static NotificadorAlertas instancia;
    private List<ObservadorAlerta> observadores;
    private EstrategiaAnalisis estrategia;

    private NotificadorAlertas() {
        this.observadores = new ArrayList<>();
        this.estrategia = new EstrategiaAnalisisBasica(); // estrategia por defecto
        System.out.println("Notificador de Alertas inicializado");
    }

    public static NotificadorAlertas obtenerInstancia() {
        if (instancia == null) {
            synchronized (NotificadorAlertas.class) {
                if (instancia == null) {
                    instancia = new NotificadorAlertas();
                }
            }
        }
        return instancia;
    }

    public void verificarYNotificar(Sensor sensor) {
        Alerta alerta = estrategia.analizar(sensor);
        if (alerta != null) {
            notificarObservadores(alerta);
        }
    }

    @Override
    public void registrarObservador(ObservadorAlerta observador) {
        if (!observadores.contains(observador)) {
            observadores.add(observador);
            System.out.println(" Observador registrado: " + observador.obtenerTipoObservador());
        } else {
            System.out.println(" Observador ya registrado: " + observador.obtenerTipoObservador());
        }
    }

    @Override
    public void eliminarObservador(ObservadorAlerta observador) {
        observadores.remove(observador);
        System.out.println("Observador eliminado: " + observador.obtenerTipoObservador());
    }

    @Override
    public void notificarObservadores(Alerta alerta) {
        System.out.println("\nNotificando " + observadores.size() + " observadores...");
        for (ObservadorAlerta observador : observadores) {
            observador.actualizar(alerta);
        }
    }

    public void establecerEstrategiaAnalisis(EstrategiaAnalisis estrategia) {
        this.estrategia = estrategia;
        System.out.println("Estrategia de analisis cambiada: " + estrategia.getClass().getSimpleName());
    }

    public int obtenerCantidadObservadores() {
        return observadores.size();
    }

}
