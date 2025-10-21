package vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.LinkedList;
import java.util.List;
import modelo.Cliente;
import modelo.HistorialAtencion;

public class SimuladorGUI extends JFrame {
    // Componentes de la UI
    private JMenuItem itemCapturar, itemRegistrarNormal, itemRegistrarUrgente, itemSalir;
    private JButton btnAtender, btnMover, btnLimpiar;
    private JTextArea areaCola, areaPila;
    private JLabel lblAtendiendoAhora, lblUrgentes, lblCola, lblMaxCola, lblMaxPila;
    private JTable tablaHistorial;
    private DefaultTableModel modeloTabla;

    public SimuladorGUI() {
        super("Simulador de Turnos (LinkedList) --- MVC");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);

        // --- Crear Paneles ---
        JPanel panelSuperior = new JPanel(new BorderLayout());
        JPanel panelCentral = new JPanel(new GridLayout(1, 2, 10, 10));
        JPanel panelInferior = new JPanel(new BorderLayout());

        // --- Menú y Toolbar ---
        crearMenu();
        panelSuperior.add(crearToolbar(), BorderLayout.NORTH);
        lblAtendiendoAhora = new JLabel("Atendiendo ahora: (sin atención en curso)", SwingConstants.CENTER);
        panelSuperior.add(lblAtendiendoAhora, BorderLayout.CENTER);

        // --- Panel Central (Cola y Pila) ---
        areaCola = new JTextArea("[vacía]");
        areaPila = new JTextArea("[vacía]");
        panelCentral.add(crearPanelScroll("COLA (head -> tail)", areaCola));
        panelCentral.add(crearPanelScroll("PILA (top -> ...)", areaPila));

        // --- Panel Inferior (Métricas e Historial) ---
        JPanel panelMetricas = new JPanel(new GridLayout(2, 2));
        lblUrgentes = new JLabel("Urgentes: 0");
        lblCola = new JLabel("Cola: 0");
        lblMaxPila = new JLabel("Máx PILA: 0");
        lblMaxCola = new JLabel("Máx COLA: 0");
        panelMetricas.add(lblUrgentes);
        panelMetricas.add(lblCola);
        panelMetricas.add(lblMaxPila);
        panelMetricas.add(lblMaxCola);

        panelInferior.add(panelMetricas, BorderLayout.WEST);

        modeloTabla = new DefaultTableModel(new String[]{"Fecha/Hora", "Tipo", "Cliente"}, 0);
        tablaHistorial = new JTable(modeloTabla);
        panelInferior.add(new JScrollPane(tablaHistorial), BorderLayout.CENTER);

        // --- Ensamblar Ventana ---
        add(panelSuperior, BorderLayout.NORTH);
        add(panelCentral, BorderLayout.CENTER);
        add(panelInferior, BorderLayout.SOUTH);
    }

    // --- Métodos de creación de componentes ---
    private void crearMenu() {
        JMenuBar menuBar = new JMenuBar();
        JMenu menuCliente = new JMenu("Cliente");
        itemCapturar = new JMenuItem("Capturar y Registrar...");
        menuCliente.add(itemCapturar);

        JMenu menuAtencion = new JMenu("Atención");
        itemSalir = new JMenuItem("Salir");
        menuAtencion.add(itemSalir);

        menuBar.add(menuCliente);
        menuBar.add(menuAtencion);
        setJMenuBar(menuBar);
    }

    private JToolBar crearToolbar() {
        JToolBar toolBar = new JToolBar();
        btnAtender = new JButton("Atender");
        btnMover = new JButton("Mover último->frente");
        btnLimpiar = new JButton("Limpiar");

        toolBar.add(btnAtender);
        toolBar.add(btnMover);
        toolBar.add(btnLimpiar);
        return toolBar;
    }

    private JPanel crearPanelScroll(String titulo, JTextArea areaTexto) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder(titulo));
        areaTexto.setEditable(false);
        panel.add(new JScrollPane(areaTexto), BorderLayout.CENTER);
        return panel;
    }

    // --- Métodos para conectar Listeners desde el Controlador ---
    public void agregarListeners(ActionListener listener) {
        itemCapturar.addActionListener(listener);
        itemSalir.addActionListener(listener);
        btnAtender.addActionListener(listener);
        btnMover.addActionListener(listener);
        btnLimpiar.addActionListener(listener);
    }

    // --- Métodos para que el Controlador actualice la Vista ---
    public void actualizarCola(LinkedList<Cliente> cola) {
        if (cola.isEmpty()) {
            areaCola.setText("[vacía]");
        } else {
            StringBuilder sb = new StringBuilder();
            for (Cliente c : cola) {
                sb.append(c.toString()).append("\n");
            }
            areaCola.setText(sb.toString());
        }
        lblCola.setText("Cola: " + cola.size());
    }

    public void actualizarPila(LinkedList<Cliente> pila) {
        if (pila.isEmpty()) {
            areaPila.setText("[vacía]");
        } else {
            StringBuilder sb = new StringBuilder();
            for (Cliente c : pila) { // Itera de top a bottom en LinkedList usada como Pila
                sb.append(c.toString()).append("\n");
            }
            areaPila.setText(sb.toString());
        }
        lblUrgentes.setText("Urgentes: " + pila.size());
    }

    public void actualizarAtencion(Cliente cliente) {
        if (cliente != null) {
            lblAtendiendoAhora.setText("Atendiendo ahora: " + cliente.toString());
        } else {
            lblAtendiendoAhora.setText("Atendiendo ahora: (sin atención en curso)");
        }
    }

    public void actualizarHistorial(List<HistorialAtencion> historial) {
        modeloTabla.setRowCount(0); // Limpiar tabla
        for (HistorialAtencion ha : historial) {
            modeloTabla.addRow(ha.toObjectArray());
        }
    }

    public void actualizarMetricas(int maxCola, int maxPila) {
        lblMaxCola.setText("Máx COLA: " + maxCola);
        lblMaxPila.setText("Máx PILA: " + maxPila);
    }

    // --- Diálogos para entrada de datos ---
    public Cliente mostrarDialogoNuevoCliente() {
        JTextField idField = new JTextField();
        JTextField nombreField = new JTextField();
        JTextField emailField = new JTextField();
        JTextField telefonoField = new JTextField();

        Object[] message = {
                "ID:", idField,
                "Nombre:", nombreField,
                "Email:", emailField,
                "Teléfono:", telefonoField
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Registrar Nuevo Cliente", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            return new Cliente(idField.getText(), nombreField.getText(), emailField.getText(), telefonoField.getText());
        }
        return null;
    }

    public String mostrarDialogoTipoCliente() {
        Object[] options = {"Atención Normal", "Atención Urgente"};
        int n = JOptionPane.showOptionDialog(this,
                "Seleccione el tipo de atención para el cliente:",
                "Tipo de Atención",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null, options, options[0]);
        return (n == JOptionPane.YES_OPTION) ? "Normal" : "Urgente";
    }
}