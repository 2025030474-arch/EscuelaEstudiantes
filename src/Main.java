package escuela;

public class Main {
    public static void main(String[] args) {
        // Crear algunos estudiantes
        Estudiante e1 = new Estudiante("Ana", 8.5);
        Estudiante e2 = new Estudiante("Luis", 5.9);
        Estudiante e3 = new Estudiante("María", 6.0);

        // Mostrar información inicial
        e1.mostrarInfo();
        e2.mostrarInfo();
        e3.mostrarInfo();

        // Cambiar calificación de Luis
        e2.setCalificacion(7.2);

        // Mostrar información actualizada
        System.out.println("Después de actualizar la nota:");
        e2.mostrarInfo();
    }
}
