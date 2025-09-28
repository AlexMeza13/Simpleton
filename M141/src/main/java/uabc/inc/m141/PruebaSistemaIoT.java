/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package uabc.inc.m141;

/**
 *
 * @author alexm
 */
public class PruebaSistemaIoT {

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== INICIO PRUEBA SISTEMA IoT ===\n");

        // Configuración inicial
        GestorSensores gestor = GestorSensores.obtenerInstancia();
        NotificadorAlertas notificador = NotificadorAlertas.obtenerInstancia();

        // Registrar observadores
        notificador.registrarObservador(new NotificadorEmail());
        notificador.registrarObservador(new NotificadorDashboard());
        notificador.registrarObservador(new NotificadorSMS());
        notificador.registrarObservador(new RegistradorLogs());

        // Crear sensores
        Sensor sensorTemperatura = new Sensor("TEMP-001", "temperatura", 25.0, "Sala de Maquinas A");
        Sensor sensorVibracion = new Sensor("VIB-001", "vibracion", 2.0, "Motor Principal");
        Sensor sensorEnergia = new Sensor("ENER-001", "energia", 800.0, "Subestacion Electrica");
        Sensor sensorHumedad = new Sensor("HUM-001", "humedad", 50.0, "Laboratorio B");
        Sensor sensorCalidadAire = new Sensor("AQ-001", "calidad_aire", 80.0, "Oficina Principal");

        gestor.registrarSensor(sensorTemperatura);
        gestor.registrarSensor(sensorVibracion);
        gestor.registrarSensor(sensorEnergia);
        gestor.registrarSensor(sensorHumedad);
        gestor.registrarSensor(sensorCalidadAire);

        System.out.println("\n=== SIMULANDO LECTURAS DE SENSORES ===\n");

        // Simular lecturas normales
        System.out.println("--- Lecturas Normales ---");
        gestor.actualizarValorSensor("TEMP-001", 45.0);
        Thread.sleep(1000);

        // Temperatura crítica
        System.out.println("\n--- Temperatura Critica ---");
        gestor.actualizarValorSensor("TEMP-001", 85.0);
        Thread.sleep(1000);

        // Vibración peligrosa
        System.out.println("\n--- Vibracion Peligrosa ---");
        gestor.actualizarValorSensor("VIB-001", 6.5);
        Thread.sleep(1000);

        // Cambiar estrategia en tiempo de ejecución
        System.out.println("\n--- Cambio de Estrategia ---");
        notificador.establecerEstrategiaAnalisis(new EstrategiaAnalisisVibracion());
        gestor.actualizarValorSensor("VIB-001", 3.5);

        // Alto consumo energético
        System.out.println("\n--- Alto Consumo Energetico ---");
        notificador.establecerEstrategiaAnalisis(new EstrategiaAnalisisEnergia());
        gestor.actualizarValorSensor("ENER-001", 1200.0);

        // Estrategia de humedad
        System.out.println("\n--- Humedad Critica ---");
        notificador.establecerEstrategiaAnalisis(new EstrategiaAnalisisHumedad());
        gestor.actualizarValorSensor("HUM-001", 85.0);
        Thread.sleep(500);

        // Estrategia de calidad del aire
        System.out.println("\n--- Calidad de Aire Critica ---");
        notificador.establecerEstrategiaAnalisis(new EstrategiaAnalisisCalidadAire());
        gestor.actualizarValorSensor("AQ-001", 110.0);
        Thread.sleep(500);

        System.out.println("\n=== ESTADiSTICAS FINALES ===");
        System.out.println("Sensores registrados: " + gestor.obtenerCantidadSensores());
        System.out.println("Observadores activos: " + notificador.obtenerCantidadObservadores());

        System.out.println("\n=== FIN PRUEBA SISTEMA IoT ===");
    }
}
