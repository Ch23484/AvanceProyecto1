
package avanceproyecto1;


public class Nodo {
    Tarea tarea;
    Nodo siguiente;

    public Nodo(Tarea tarea) {
        this.tarea = tarea;
        this.siguiente = null;
    }
    
    // Getter y setter de tarea
    public Tarea getTarea() {
        return tarea;
    }
    
    // Getter y setter de siguiente
    public Nodo getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(Nodo siguiente) {
        this.siguiente = siguiente;
    }
}