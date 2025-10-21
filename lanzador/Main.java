package lanzador;

import controlador.AppController;
import modelo.GestionTurnos;
import vista.SimuladorGUI;
import javax.swing.SwingUtilities;

/**
 * Clase principal que inicia la aplicación del Simulador de Turnos.
 * Su única responsabilidad es crear e interconectar los componentes
 * de la arquitectura MVC (Modelo, Vista, Controlador).
 */
public class Main {

    public static void main(String[] args) {
        // Se utiliza SwingUtilities.invokeLater para asegurar que la creación
        // y manipulación de la interfaz gráfica (GUI) se realice en el hilo
        // de despacho de eventos (EDT). Esto es crucial para evitar problemas
        // de concurrencia y asegurar que la aplicación sea estable.
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                // Llama al método que realmente construye y lanza la aplicación.
                iniciarAplicacion();
            }
        });
    }

    /**
     * Crea y conecta las instancias de Modelo, Vista y Controlador.
     */
    private static void iniciarAplicacion() {
        // --- Paso 1: Crear el Modelo ---
        // El modelo contiene todos los datos y la lógica de negocio.
        // Es independiente de la interfaz de usuario.
        GestionTurnos modelo = new GestionTurnos();

        // --- Paso 2: Crear la Vista ---
        // La vista es la ventana gráfica que el usuario ve.
        // En este punto, es solo un componente visual vacío sin lógica.
        SimuladorGUI vista = new SimuladorGUI();

        // --- Paso 3: Crear el Controlador ---
        // El controlador actúa como el puente. Se le entregan el modelo y la vista
        // para que pueda coordinar la comunicación entre ambos.
        // Al crearse, el controlador se auto-asigna como listener de los eventos de la vista.
        AppController controlador = new AppController(modelo, vista);

        // --- Paso 4: Hacer visible la aplicación ---
        // Una vez que todos los componentes están creados y conectados,
        // se muestra la ventana principal al usuario.
        vista.setVisible(true);
    }
}