package modelo;

import java.util.LinkedList;
import java.util.ArrayList;
import java.util.List;

public class GestionTurnos {

    // Estructuras de datos principales como lo indica el documento [cite: 11]
    private final LinkedList<Cliente> colaTurnos; // FIFO para atención normal [cite: 12]
    private final LinkedList<Cliente> pilaUrgentes; // LIFO para atención urgente [cite: 13]

    private Cliente clienteEnAtencion;
    private final List<HistorialAtencion> historial;

    // Métricas [cite: 33]
    private int maxCola;
    private int maxPila;
    private int atendidosNormal;
    private int atendidosUrgente;

    public GestionTurnos() {
        this.colaTurnos = new LinkedList<>();
        this.pilaUrgentes = new LinkedList<>();
        this.historial = new ArrayList<>();
        this.clienteEnAtencion = null;
        this.maxCola = 0;
        this.maxPila = 0;
        this.atendidosNormal = 0;
        this.atendidosUrgente = 0;
    }

    // --- Operaciones Principales ---

    /**
     * Agrega un cliente a la cola de atención normal (FIFO).
     * Usa el método offer() como se especifica. [cite: 16]
     */
    public void agregarClienteNormal(Cliente cliente) {
        colaTurnos.offer(cliente);
        actualizarMaxCola();
    }

    /**
     * Agrega un cliente a la pila de atención urgente (LIFO).
     * Usa el método push() como se especifica. [cite: 20]
     */
    public void agregarClienteUrgente(Cliente cliente) {
        pilaUrgentes.push(cliente);
        actualizarMaxPila();
    }

    /**
     * Atiende al siguiente cliente. Prioriza urgentes. [cite: 10, 31]
     * Si hay urgentes, atiende de la pila (LIFO).
     * Si no, atiende de la cola (FIFO).
     */
    public void atenderSiguiente() {
        if (!pilaUrgentes.isEmpty()) {
            // Atender urgente con pop() [cite: 21]
            clienteEnAtencion = pilaUrgentes.pop();
            atendidosUrgente++;
            historial.add(new HistorialAtencion("Urgente", clienteEnAtencion));
        } else if (!colaTurnos.isEmpty()) {
            // Atender normal con poll() [cite: 18]
            clienteEnAtencion = colaTurnos.poll();
            atendidosNormal++;
            historial.add(new HistorialAtencion("Normal", clienteEnAtencion));
        } else {
            clienteEnAtencion = null; // Nadie a quien atender
        }
    }

    /**
     * Mueve el último cliente de la cola normal al frente.
     * Operación administrativa usando Deque. [cite: 22, 23, 25]
     */
    public void moverUltimoAlFrente() {
        if (colaTurnos.size() > 1) {
            Cliente ultimo = colaTurnos.pollLast(); // Saca el último
            colaTurnos.offerFirst(ultimo); // Lo pone al principio
        }
    }

    public void limpiarTodo() {
        colaTurnos.clear();
        pilaUrgentes.clear();
        historial.clear();
        clienteEnAtencion = null;
        maxCola = 0;
        maxPila = 0;
        atendidosNormal = 0;
        atendidosUrgente = 0;
    }

    // --- Métodos para actualizar métricas ---

    private void actualizarMaxCola() {
        if (colaTurnos.size() > maxCola) {
            maxCola = colaTurnos.size();
        }
    }

    private void actualizarMaxPila() {
        if (pilaUrgentes.size() > maxPila) {
            maxPila = pilaUrgentes.size();
        }
    }

    // --- Getters para que la Vista pueda consultar el estado ---

    public LinkedList<Cliente> getColaTurnos() { return colaTurnos; }
    public LinkedList<Cliente> getPilaUrgentes() { return pilaUrgentes; }
    public Cliente getClienteEnAtencion() { return clienteEnAtencion; }
    public int getMaxCola() { return maxCola; }
    public int getMaxPila() { return maxPila; }
    public List<HistorialAtencion> getHistorial() { return historial; }
}