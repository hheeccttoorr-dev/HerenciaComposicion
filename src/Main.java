/*
 1. Gato y Animal: herencia, porque un gato es un animal.
 2. Biblioteca y Libro: composición, porque una biblioteca tiene libros.
 3. Gerente y Empleado: herencia, porque un gerente es un empleado.
 4. Bicicleta y Rueda: composición, porque una bicicleta tiene ruedas.
 5. Estudiante y Asignatura: composición, porque un estudiante tiene asignaturas.
 */
public class Main {
    public static void main(String[] args) {

        // Prueba de la bicicleta
        Bicicleta bici = new Bicicleta("Orbea", 29, 29);
        bici.mostrarInformacion();

        // Prueba de la biblioteca: intentamos añadir 6 libros
        Biblioteca biblioteca = new Biblioteca("Biblioteca Municipal");
        for (int i = 1; i <= 6; i++) {
            boolean anadido = biblioteca.agregarLibro(new Libro("Libro " + i));
            System.out.println("Libro " + i + " añadido: " + anadido);
        }
        biblioteca.mostrarLibros();
    }
}
