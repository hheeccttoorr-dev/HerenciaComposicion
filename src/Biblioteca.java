// Composición: una Biblioteca tiene libros
public class Biblioteca {

    private String nombre;
    private Libro[] libros = new Libro[5];
    private int contador = 0;   // cuántos libros hay guardados

    public Biblioteca(String nombre) {
        this.nombre = nombre;
    }

    // Añade un libro; devuelve false si el array está lleno
    public boolean agregarLibro(Libro libro) {
        if (contador == libros.length) {
            return false;
        }
        libros[contador] = libro;
        contador++;
        return true;
    }

    // Recorre el array y muestra los libros guardados
    public void mostrarLibros() {
        System.out.println("Libros de " + nombre + ":");
        for (int i = 0; i < contador; i++) {
            System.out.println("- " + libros[i].getTitulo());
        }
    }
}
