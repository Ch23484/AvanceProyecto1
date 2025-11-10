
package avanceproyecto1;

public class PilaTareas {
    private Nodo cima; // Nodo superior de la pila

    public PilaTareas() {
        this.cima = null;
    }

     // Método para agregar una tarea (PUSH)
    public void push(Tarea tarea) {
        Nodo nuevo = new Nodo(tarea);
        nuevo.setSiguiente(cima);
        cima = nuevo;
        System.out.println("Tarea agregada a la pila: " + tarea.getNombre());
    }

    // Método para eliminar la tarea más reciente (POP)
    public void pop() {
        if (cima != null) {
            System.out.println("Tarea eliminada de la pila: " + cima.getTarea().getNombre());
            cima = cima.getSiguiente();
        } else {
            System.out.println("La pila está vacía.");
        }
    }

    public void mostrarPila() {
        System.out.println("\n-- Tareas en la Pila --");
        Nodo temp = cima;
        if (temp == null) {
            System.out.println("No hay tareas en la pila.");
        }
        while (temp != null) {
            temp.getTarea().mostrarTarea();
            temp = temp.getSiguiente();
        }
    }
}