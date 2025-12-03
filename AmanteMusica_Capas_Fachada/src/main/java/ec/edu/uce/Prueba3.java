package ec.edu.uce;

import ec.edu.uce.excepciones.FachadaException;
import ec.edu.uce.fachadas.FachadaArreglos;
import ec.edu.uce.interfaces.IFachada;
import ec.edu.uce.objetosNegocio.Cancion;
import ec.edu.uce.objetosNegocio.Genero;
import ec.edu.uce.objetosNegocio.Pelicula;
import ec.edu.uce.objetosNegocio.Periodo;
import ec.edu.uce.objetosServicio.Fecha;


import java.util.ArrayList;
import java.util.Vector;

public class Prueba3 {
    public static void main(String[] args) {
        // La instancia de Prueba3 no es necesaria para la lógica de la Fachada.
        // Prueba3 prueba3 = new Prueba3();

        // Crean la fachada
        IFachada fachada = new FachadaArreglos();

        // CAMBIO CLAVE: Cambiamos Vector lista = null;
        // Declaramos variables de tipo ArrayList tipadas por el objeto que contienen.
        ArrayList<?> listaMedios = null; // Para listas de Medios/Canciones/Peliculas (usaremos el tipo que devuelva la fachada)
        ArrayList<Genero> listaGeneros = null; // Para las consultas de Géneros

        Genero genero = null;
        Cancion cancion = null;

        // --- PRUEBA DE GÉNEROS (CRUD) ---

        // Se crean seis géneros
        Genero genero1 = new Genero("GC001", "Balada", 'C');
        Genero genero2 = new Genero("GC002", "Bossanova", 'C');
        Genero genero3 = new Genero("GC003", "Rock", 'C');
        Genero genero4 = new Genero("GP001", "Drama", 'P');
        Genero genero5 = new Genero("GP002", "Ciencia Ficción", 'P');
        Genero genero6 = new Genero("GP003", "Comedia", 'P');

        // Se agrega el género 1
        try {
            fachada.agrega(genero1);
            System.out.println("Se agrego el género 1 (Balada) al catálogo de géneros");
        } catch(FachadaException fe) {
            System.out.println("Error: " + fe.getMessage() + " 1");
        }

        // Se agrega el género 2
        try {
            fachada.agrega(genero2);
            System.out.println("Se agrego el género 2 (Bossanova) al catálogo de géneros");
        } catch(FachadaException fe) {
            System.out.println("Error: " + fe.getMessage() + " 2");
        }

        // Se agrega el género 3
        try {
            fachada.agrega(genero3);
            System.out.println("Se agrego el género 3 (Rock) al catálogo de géneros");
        } catch(FachadaException fe) {
            System.out.println("Error: " + fe.getMessage() + " 3");
        }

        // Se intenta agregar de nuevo el género 1 (debe fallar)
        try {
            fachada.agrega(genero1);
            System.out.println("Se agrego el género 1 al catálogo de géneros (DEBE FALLAR)");
        } catch(FachadaException fe) {
            System.out.println("Error esperado: " + fe.getMessage() + " 1"); // Muestra el mensaje de error amistoso
        }

        // Se agrega el género 4
        try {
            fachada.agrega(genero4);
            System.out.println("Se agrego el género 4 (Drama) al catálogo de géneros");
        } catch(FachadaException fe) {
            System.out.println("Error: " + fe.getMessage() + " 4");
        }

        // Se agrega el género 5
        try {
            fachada.agrega(genero5);
            System.out.println("Se agrego el género 5 (Ciencia Ficción) al catálogo de géneros");
        } catch(FachadaException fe) {
            System.out.println("Error: " + fe.getMessage() + " 5");
        }

        // Se agrega el género 6
        try {
            fachada.agrega(genero6);
            System.out.println("Se agrego el género 6 (Comedia) al catálogo de géneros");
        } catch(FachadaException fe) {
            System.out.println("Error: " + fe.getMessage() + " 6");
        }

        // Despliega el contenido del catalogo de géneros
        System.out.println("\n--- Lista Total de Géneros ---");
        try {
            listaGeneros = fachada.consultarGeneros();
            System.out.println(listaGeneros);
        } catch(FachadaException fe) {
            System.out.println("Error: " + fe.getMessage());
        }

        // Se modifica el genero de clave "GC002", a "Samba"
        try {
            genero = fachada.obten(new Genero("GC002"));
            genero.setNombre("Samba"); // Cambiamos el nombre del objeto obtenido
            fachada.actualiza(genero); // Actualizamos el catálogo con el objeto modificado
            System.out.println("Se actualizo el genero de clave GC002 a 'Samba'");
        } catch(FachadaException fe) {
            System.out.println("Error: " + fe.getMessage() + "GC002");
        }

        // Se elimina el género "GP003" del catalogo de generos
        try {
            fachada.elimina(new Genero("GP003"));
            System.out.println("Se elimino el genero de clave GP003 (Comedia)");
        } catch(FachadaException fe) {
            System.out.println("Error: " + fe.getMessage() + "GP003");
        }

        // Se elimina el género "GP004" (inexistente) del catalogo de generos
        try {
            fachada.elimina(new Genero("GP004"));
            System.out.println("Se elimino el genero de clave GP004 (DEBE FALLAR)");
        } catch(FachadaException fe) {
            System.out.println("Error esperado: " + fe.getMessage() + " GC004");
        }

        // Despliega el contenido del catalogo de géneros después de modificaciones
        System.out.println("\n--- Lista de Géneros (Actualizada) ---");
        try {
            listaGeneros = fachada.consultarGeneros();
            System.out.println(listaGeneros);
        } catch(FachadaException fe) {
            System.out.println("Error: " + fe.getMessage());
        }

        // Despliega el contenido del catalogo de géneros de canciones
        System.out.println("\n--- Lista de Géneros de Canciones ---");
        try {
            listaGeneros = fachada.consultarGenerosCanciones();
            System.out.println(listaGeneros);
        } catch(FachadaException fe) {
            System.out.println("Error: " + fe.getMessage());
        }

        // Despliega el contenido del catalogo de género de películas
        System.out.println("\n--- Lista de Géneros de Películas ---");
        try {
            listaGeneros = fachada.consultarGenerosPeliculas();
            System.out.println(listaGeneros);
        } catch(FachadaException fe) {
            System.out.println("Error: " + fe.getMessage());
        }

        // --- PRUEBA DE CANCIONES (CRUD y Filtros) ---

        // Se crean tres canciones
        Cancion cancion1 = new Cancion("C0001", "The long and winding road",
                genero1, "The Beatles", "John Lennon",
                "Let it be", 3, new Fecha(24, 3, 1970));
        Cancion cancion2 = new Cancion("C0002", "Garota de Ipanema", genero2,
                "Los Indios Tabajaras",
                "Antonio Carlos Jobim",
                "Bossanova Jazz Vol. 1", 3,
                new Fecha(1, 12, 1970));
        Cancion cancion3 = new Cancion("C0003", "Desafinado", genero2,
                "Joao Gilberto", "Joao Gilberto",
                "Bossanova Jazz Vol. 1", 3,
                new Fecha(3, 12, 1980));

        // Se agrega la canción 1
        try {
            fachada.agrega(cancion1);
            System.out.println("\nSe agrego la cancion 1 (The long and winding road)");
        } catch(FachadaException fe) {
            System.out.println("Error: " + fe.getMessage() + " 1");
        }

        // Se intenta agregar de nuevo la canción 1 (debe fallar)
        try {
            fachada.agrega(cancion1);
            System.out.println("Se agrego la cancion 1 (DEBE FALLAR)");
        } catch(FachadaException fe) {
            System.out.println("Error esperado: " + fe.getMessage() + " 1");
        }

        // Se agrega la canción 2
        try {
            fachada.agrega(cancion2);
            System.out.println("Se agrega la cancion 2 (Garota de Ipanema)");
        } catch(FachadaException fe) {
            System.out.println("Error: " + fe.getMessage() + " 2");
        }

        // Se agrega la canción 3
        try {
            fachada.agrega(cancion3);
            System.out.println("Se agrega la cancion 3 (Desafinado)");
        } catch(FachadaException fe) {
            System.out.println("Error: " + fe.getMessage() + " 3");
        }

        // Se lista el catálogo de canciones
        System.out.println("\n--- Lista Total de Canciones ---");
        try {
            // CAMBIO CLAVE: Usamos el tipo ArrayList<Cancion>
            ArrayList<Cancion> listaCanciones = fachada.consultarCanciones();
            System.out.println("Total de Canciones: " + listaCanciones.size());
            System.out.println(listaCanciones);
        } catch(FachadaException fe) {
            System.out.println("Error: " + fe.getMessage());
        }

        // Se actualiza la canción de clave "C0001" al genero "GC003" (Rock)
        try {
            genero = fachada.obten(new Genero("GC003"));
            if(genero != null) {
                cancion = fachada.obten(new Cancion("C0001"));
                if(cancion != null) {
                    cancion.setGenero(genero);
                    fachada.actualiza(cancion);
                    System.out.println("Se actualizo la canción C0001 al genero Rock (GC003)");
                } else System.out.println("No existe la canción C0001");
            } else System.out.println("No existe el género GC003");
        } catch(FachadaException fe) {
            System.out.println("Error: " + fe.getMessage());
        }

        // Se elimina la canción de clave "C0003"
        try {
            fachada.elimina(new Cancion("C0003"));
            System.out.println("Se elimina la cancion de clave C0003 (Desafinado)");
        } catch(FachadaException fe) {
            System.out.println("Error: " + fe.getMessage() + " C0003");
        }

        // Se lista el catálogo de canciones después de la eliminación
        System.out.println("\n--- Lista Total de Canciones (Después de Eliminar) ---");
        try {
            ArrayList<Cancion> listaCanciones = fachada.consultarCanciones();
            System.out.println("Total de Canciones: " + listaCanciones.size());
            System.out.println(listaCanciones);
        } catch(FachadaException fe) {
            System.out.println("Error: " + fe.getMessage());
        }

        // Se lista las canciones con el interprete "The Beatles"
        System.out.println("\n--- Lista de Canciones de The Beatles ---");
        try {
            // CAMBIO CLAVE: Usamos el tipo ArrayList<Cancion>
            ArrayList<Cancion> listaCanciones = fachada.consultarCancionesInterprete("The Beatles");
            System.out.println("Total: " + listaCanciones.size());
            System.out.println(listaCanciones);
        } catch(FachadaException fe) {
            System.out.println("Error: " + fe.getMessage());
        }

        // Se lista las canciones de samba, "GC002"
        System.out.println("\n--- Lista de Canciones de Samba (GC002) ---");
        try {
            // CAMBIO CLAVE: Usamos el tipo ArrayList<Cancion>
            ArrayList<Cancion> listaCanciones = fachada.consultarCancionesGenero("GC002");
            System.out.println("Total: " + listaCanciones.size());
            System.out.println(listaCanciones);
        } catch(FachadaException fe) {
            System.out.println("Error: " + fe.getMessage());
        }

        // --- PRUEBA DE PELÍCULAS ---

        // Se crean dos peliculas
        Pelicula pelicula1 = new Pelicula("P000001", "Casa Blanca", genero4,
                "Humphrey Bogart", "Ingrid Bergman",
                "Michael Curtiz", 102,
                new Fecha(1, 1, 1942));
        Pelicula pelicula2 = new Pelicula("P000002", "2001 Space Odyssey",
                genero5, "Keir Dullea",
                "Gary Lockwood", "Stanley Kubrick",
                141, new Fecha(1, 1, 1968));

        // Se agrega la película 1 al catálogo de películas
        try {
            fachada.agrega(pelicula1);
            System.out.println("\nSe agrego la película 1 (Casa Blanca)");
        } catch(FachadaException fe) {
            System.out.println("Error: " + fe.getMessage() + " 1");
        }

        // Se agrega la película 2 al catálogo de películas
        try {
            fachada.agrega(pelicula2);
            System.out.println("Se agrego la película 2 (2001 Space Odyssey)");
        } catch(FachadaException fe) {
            System.out.println("Error: " + fe.getMessage() + " 2");
        }

        // Se lista el catálogo de películas
        System.out.println("\n--- Lista Total de Películas ---");
        try {
            // CAMBIO CLAVE: Usamos el tipo ArrayList<Pelicula>
            ArrayList<Pelicula> listaPeliculas = fachada.consultarPeliculas();
            System.out.println("Total de Películas: " + listaPeliculas.size());
            System.out.println(listaPeliculas);
        } catch(FachadaException fe) {
            System.out.println("Error: " + fe.getMessage());
        }

        // Se lista las películas de Ingrid Bergman
        System.out.println("\n--- Lista de Películas de Ingrid Bergman ---");
        try {
            // CAMBIO CLAVE: Usamos el tipo ArrayList<Pelicula>
            ArrayList<Pelicula> listaPeliculas = fachada.consultarPeliculasActor("Ingrid Bergman");
            System.out.println("Total: " + listaPeliculas.size());
            System.out.println(listaPeliculas);
        } catch(FachadaException fe) {
            System.out.println("Error: " + fe.getMessage());
        }

        // Lista de peliculas en el periodo: 1/01/1960 a 1/01/1970
        Periodo periodo = new Periodo(new Fecha(1, 1, 1960),
                new Fecha(1, 1, 1970));
        System.out.println("\n--- Lista de Películas en el Periodo: " + periodo + " ---");
        try {
            // CAMBIO CLAVE: Usamos el tipo ArrayList<Pelicula>
            ArrayList<Pelicula> listaPeliculas = fachada.consultarPeliculasPeriodo(periodo);
            System.out.println("Total: " + listaPeliculas.size());
            System.out.println(listaPeliculas);
        } catch(FachadaException fe) {
            System.out.println("Error: " + fe.getMessage());
        }
    }
}
