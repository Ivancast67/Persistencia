package run;

import entities.Autor;
import services.dao.MyDao;
import services.interfaces.ICRUD;

import java.util.List;

public class Main {

    // Se inicializa la interfaz DAO con su implementación
    public static final ICRUD dao = new MyDao();

    public static void insertarAutor() {
        System.out.println("--- 1. INSERTANDO AUTORES ---");

        // Autor 1
        Autor a = new Autor();
        a.setNombre("Gabriel Garcia Marquez");
        a.setNacionalidad("Mexicana");
        dao.insert(a);

        // Autor 2
        Autor r = new Autor();
        r.setNombre("Ruben Dario");
        r.setNacionalidad("Nicaraguense");
        dao.insert(r);

        System.out.println("Inserción completada.");
    }

    public static void listarAutores() {
        System.out.println("\n--- 2. LISTANDO AUTORES ---");
        // Usa el NamedQuery "autores.All" definido en la entidad Autor
        List<Autor> autores = dao.getAll("autores.All", Autor.class);

        if (autores != null) {
            autores.forEach(autor ->
                    System.out.println("ID: " + autor.getId() + " | Nombre: " + autor.getNombre() + " | Nacionalidad: " + autor.getNacionalidad())
            );
        } else {
            System.out.println("No se pudieron recuperar los autores.");
        }
    }

    public static void editarAutor() {
        System.out.println("\n--- 3. EDITANDO AUTOR (ID: 1) ---");
        // Busca el Autor con ID 1. Se usa 1 como Integer para findById.
        Autor a = dao.findById(1, Autor.class);

        if (a != null) {
            System.out.println("Autor original encontrado: " + a.getNombre() + " - " + a.getNacionalidad());
            a.setNacionalidad("Colombiana"); // Se edita la nacionalidad
            dao.update(a);
            System.out.println("Autor ID 1 editado a Nacionalidad: " + a.getNacionalidad());
        } else {
            System.out.println("Autor con ID 1 no encontrado para editar.");
        }
    }

    public static void eliminarAutor() {
        System.out.println("\n--- 4. ELIMINANDO AUTOR (ID: 2) ---");
        // Busca el Autor con ID 2
        Autor a = dao.findById(2, Autor.class);

        if (a != null) {
            String nombreEliminado = a.getNombre();
            dao.delete(a);
            System.out.println("Autor ID 2 (" + nombreEliminado + ") eliminado con éxito.");
        } else {
            System.out.println("Autor con ID 2 no encontrado para eliminar.");
        }
    }

    public static void main(String[] args) {
        // Flujo de ejecución para probar las operaciones CRUD
        insertarAutor();
        listarAutores();

        editarAutor();
        listarAutores(); // Verificación de edición

        eliminarAutor();
        listarAutores(); // Verificación de eliminación
    }
}