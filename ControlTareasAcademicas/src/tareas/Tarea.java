package tareas;

public class Tarea implements Comparable<Tarea> {
    private String codigo;
    private String descripcion;
    private int prioridad; // Ejemplo: 1 = Alta, 2 = Media, 3 = Baja
    private String estado; // "Pendiente" o "Completada"

    // Constructor
    public Tarea(String codigo, String descripcion, int prioridad) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.prioridad = prioridad;
        this.estado = "Pendiente"; // Por defecto, toda tarea inicia pendiente
    }

    // Métodos Getters y Setters
    public String getCodigo() { return codigo; }
    public String getDescripcion() { return descripcion; }
    public int getPrioridad() { return prioridad; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    // Criterio de ordenamiento: Por prioridad de menor a mayor valor numérico (1, 2, 3...)
    @Override
    public int compareTo(Tarea otra) {
        return Integer.compare(this.prioridad, otra.getPrioridad());
    }

    @Override
    public String toString() {
        return String.format("Código: %-6s | Desc: %-20s | Prioridad: %-2d | Estado: %s", 
                codigo, descripcion, prioridad, estado);
    }
}