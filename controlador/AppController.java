package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import modelo.Cliente;
import modelo.GestionTurnos;
import vista.SimuladorGUI;

public class AppController implements ActionListener {
    private final GestionTurnos modelo;
    private final SimuladorGUI vista;

    public AppController(GestionTurnos modelo, SimuladorGUI vista) {
        this.modelo = modelo;
        this.vista = vista;
        // Conectar la vista con este controlador
        this.vista.agregarListeners(this);
        // Inicializar la vista con el estado actual del modelo
        actualizarVistaCompleta();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        switch (command) {
            case "Capturar y Registrar...":
                registrarNuevoCliente();
                break;
            case "Atender":
                modelo.atenderSiguiente();
                break;
            case "Mover último->frente":
                modelo.moverUltimoAlFrente();
                break;
            case "Limpiar":
                modelo.limpiarTodo();
                break;
            case "Salir":
                System.exit(0);
                break;
        }
        // Después de cada acción, actualizar toda la GUI [cite: 14]
        actualizarVistaCompleta();
    }

    private void registrarNuevoCliente() {
        Cliente nuevoCliente = vista.mostrarDialogoNuevoCliente();
        if (nuevoCliente != null) {
            String tipo = vista.mostrarDialogoTipoCliente();
            if (tipo.equals("Normal")) {
                modelo.agregarClienteNormal(nuevoCliente);
            } else {
                modelo.agregarClienteUrgente(nuevoCliente);
            }
        }
    }

    private void actualizarVistaCompleta() {
        vista.actualizarCola(modelo.getColaTurnos());
        vista.actualizarPila(modelo.getPilaUrgentes());
        vista.actualizarAtencion(modelo.getClienteEnAtencion());
        vista.actualizarHistorial(modelo.getHistorial());
        vista.actualizarMetricas(modelo.getMaxCola(), modelo.getMaxPila());
    }
}