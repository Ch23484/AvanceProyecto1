
package avanceproyecto1;

public class ListaTareas {
    private Nodo cabeza;

    public ListaTareas() {
        this.cabeza = null;
    }

    public void insertar(Tarea tarea) {
        Nodo nuevo = new Nodo(tarea);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo temp = cabeza;
            while (temp.getSiguiente() != null) {
                temp = temp.getSiguiente();
            }
            temp.setSiguiente(nuevo);
        }
        System.out.println("Tarea agregada a la lista: " + tarea.getNombre());
    }

    public void eliminar(String nombre) {
        if (cabeza == null) {
            System.out.println("La lista está vacía.");
            return;
        }

        if (cabeza.getTarea().getNombre().equals(nombre)) {
            cabeza = cabeza.getSiguiente();
            System.out.println("Tarea eliminada: " + nombre);
            return;
        }

        Nodo temp = cabeza;
        while (temp.getSiguiente() != null && !temp.getSiguiente().getTarea().getNombre().equals(nombre)) {
            temp = temp.getSiguiente();
        }

        if (temp.getSiguiente() == null) {
            System.out.println("Tarea no encontrada: " + nombre);
        } else {
            System.out.println("Tarea eliminada: " + temp.getSiguiente().getTarea().getNombre());
            temp.setSiguiente(temp.getSiguiente().getSiguiente());
        }
    }

    public void mostrarLista() {
        System.out.println("\n-- Tareas en la Lista --");
        Nodo temp = cabeza;
        if (temp == null) {
            System.out.println("No hay tareas en la lista.");
        }
        while (temp != null) {
            temp.getTarea().mostrarTarea();
            temp = temp.getSiguiente();
        }
    }
}