
package avanceproyecto1;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Simulación del Sistema de Gestión de Tareas ===\n");

        //PILA 
        System.out.println("---- PRUEBA DE PILA (Tareas Urgentes) ----");
        PilaTareas pila = new PilaTareas();

        pila.push(new Tarea("Revisar servidor", "IT", "Alta"));
        pila.push(new Tarea("Actualizar software", "IT", "Media"));
        pila.push(new Tarea("Reiniciar base de datos", "IT", "Alta"));

        pila.mostrarPila();
        pila.pop();
        pila.mostrarPila();

        // COLA 
        System.out.println("\n---- PRUEBA DE COLA (Tareas Regulares) ----");
        ColaTareas cola = new ColaTareas();

        cola.enqueue(new Tarea("Entregar reporte", "Administración", "Baja"));
        cola.enqueue(new Tarea("Revisar inventario", "Almacén", "Media"));
        cola.enqueue(new Tarea("Reunión semanal", "Recursos Humanos", "Baja"));

        cola.mostrarCola();
        cola.dequeue();
        cola.mostrarCola();

        //  LISTA 
        System.out.println("\n---- PRUEBA DE LISTA (Tareas Generales) ----");
        ListaTareas lista = new ListaTareas();

        lista.insertar(new Tarea("Capacitación de personal", "RH", "Media"));
        lista.insertar(new Tarea("Mantenimiento general", "Servicios", "Baja"));
        lista.insertar(new Tarea("Compra de equipo", "Compras", "Alta"));

        lista.mostrarLista();
        lista.eliminar("Mantenimiento general");
        lista.mostrarLista();

        System.out.println("\n=== FIN DE LA SIMULACIÓN ===");
    }
}
