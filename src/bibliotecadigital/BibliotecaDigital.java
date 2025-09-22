package bibliotecadigital;

public class BibliotecaDigital {
    public static void main(String[] args) {
        // Crear biblioteca
        Biblioteca bib = new Biblioteca();

        // Añadir algunos elementos de prueba
        Libro l1 = new Libro("Crimen y Castigo", "F. Dostoievski", 1866, 720, "978-0140449136");
        Revista r1 = new Revista("National Geographic", "Varios", 2024, 120, 412);
        Comic c1 = new Comic("Watchmen", "Alan Moore", 1986, 416, "Dave Gibbons");

        bib.agregar(l1);
        bib.agregar(r1);
        bib.agregar(c1);

        // Listar catálogo
        System.out.println("=== Catálogo de la biblioteca ===");
        for (Publicacion p : bib.listar()) {
            System.out.println(p);
        }

        // Marcar favorito y avanzar páginas
        l1.marcarFavorito(true);
        l1.avanzarPaginas(100);

        // Mostrar de nuevo
        System.out.println("\n=== Después de leer un libro y marcarlo como favorito ===");
        for (Publicacion p : bib.listar()) {
            System.out.println(p);
        }

        // Buscar por título
        System.out.println("\n=== Buscar por título 'Crime' ===");
        for (Publicacion p : bib.buscarPorTitulo("Crimen")) {
            System.out.println(p);
        }

        // Ver favoritos
        System.out.println("\n=== Favoritos ===");
        for (Publicacion p : bib.favoritos()) {
            System.out.println(p);
        }
    }
}
