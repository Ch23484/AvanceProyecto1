
package avanceproyecto1;

public class Tarea {
    //Guarda los datos de una tarea.
    private String nombre;
    private String departamento;
    private String urgencia;

    
    // Constructor
    public Tarea(String nombre, String departamento, String urgencia) {
        this.nombre = nombre;
        this.departamento = departamento;
        this.urgencia = urgencia;
    }

    // Métodos getters y setters (encapsulación)
    public String getNombre() {
        return nombre;
    }

    public String getDepartamento() {
        return departamento;
    }

    public String getUrgencia() {
        return urgencia;
    }
    
    // Mostrar información de la tarea
    public void mostrarTarea() {
        System.out.println("Tarea: " + nombre + " | Departamento: " + departamento + " | Urgencia: " + urgencia);
    }
}