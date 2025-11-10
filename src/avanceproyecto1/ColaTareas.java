
package avanceproyecto1;

public class ColaTareas {
    private Nodo frente;
    private Nodo fin;

    public ColaTareas() {
        this.frente = null;
        this.fin = null;
    }

    public void enqueue(Tarea tarea) {
        Nodo nuevo = new Nodo(tarea);
        if (fin != null) {
            fin.setSiguiente(nuevo);
        }
        fin = nuevo;
        if (frente == null) {
            frente = nuevo;
        }
        System.out.println("Tarea agregada a la cola: " + tarea.getNombre());
    }

    public void dequeue() {
        if (frente != null) {
            System.out.println("Tarea eliminada de la cola: " + frente.getTarea().getNombre());
            frente = frente.getSiguiente();
            if (frente == null) fin = null;
        } else {
            System.out.println("La cola está vacía.");
        }
    }

    public void mostrarCola() {
        System.out.println("\n-- Tareas en la Cola --");
        Nodo temp = frente;
        if (temp == null) {
            System.out.println("No hay tareas en la cola.");
        }
        while (temp != null) {
            temp.getTarea().mostrarTarea();
            temp = temp.getSiguiente();
        }
    }
}