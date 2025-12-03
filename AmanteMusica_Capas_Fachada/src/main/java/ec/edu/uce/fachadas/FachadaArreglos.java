package ec.edu.uce.fachadas;

import ec.edu.uce.excepciones.FachadaException;
import ec.edu.uce.excepciones.PersistenciaException;
import ec.edu.uce.interfaces.IFachada;
import ec.edu.uce.objetosNegocio.*;
import ec.edu.uce.persistencia.Canciones;
import ec.edu.uce.persistencia.Generos;
import ec.edu.uce.persistencia.Peliculas;

import java.util.ArrayList;
import java.util.Vector;


public class FachadaArreglos implements IFachada {
    private Generos catalogoGeneros;
    private Canciones catalogoCanciones;
    private Peliculas catalogoPeliculas;

    /**
     * Este constructor crea los objetos con las colecciones (ArrayList) para
     * almacenar los géneros, canciones y películas
     */

    public FachadaArreglos() {
        // Crea un objeto del tipo Generos para accesar a la tabla canciones
        catalogoGeneros = new Generos(50);
        // Crea un objeto del tipo Canciones para accesar a la tabla canciones
        catalogoCanciones = new Canciones(1000);
        // Crea un objeto del tipo Peliculas para accesar a la tabla peliculas
        catalogoPeliculas = new Peliculas(1000);
    }

    /**
     * Obtiene una canción del catálogo de canciones
     *
     * @param cancion Cancion a obtener
     * @return La canción si existe, null en caso contrario
     */
    public Cancion obten(Cancion cancion) {
        //obten la cancion
        return catalogoCanciones.obten(cancion);
    }

    /**
     * Agrega una canción al catálogo de canciones. No se permiten canciones
     * con claves repetidas
     *
     * @param cancion Cancion a agregar
     * @throws FachadaException Si no se puede agregar la canción al
     *                          catálogo de canciones.
     */
    public void agrega(Cancion cancion) throws FachadaException {
        Cancion cancionBuscada;
        //Busca la cancion en el arreglo con la misma clave
        cancionBuscada = catalogoCanciones.obten(cancion);

        //si la hay, no se agrega al arreglo
        if (cancionBuscada != null) throw new FachadaException("Cancion repetida");
        try {
            catalogoCanciones.agrega(cancion);
        } catch (PersistenciaException pe) {
            //Aqui se envuelve la excepcion PersistenciaExcepcion
            //en la excepcion FachadaException y se relanza
            throw new FachadaException("No se puede agregar la cancion", pe);
        }
    }

    public void actualiza(Cancion cancion) throws FachadaException {
        try {
            //Actualiza la cancion del catalogo
            catalogoCanciones.actualiza(cancion);
        } catch (PersistenciaException pe) {
            //Aqui se envuelve la excepcion PersistenciaExcepcion
            // en la excepcion FachadaExcepcion y se lanza
            throw new FachadaException("No se puede actualizar lacancion", pe);
        }
    }

    public void elimina(Cancion cancion) throws FachadaException {
        //Elimina la cancion del catalogo
        try {
            catalogoCanciones.elimina(cancion);
        } catch (PersistenciaException pe) {
            //Aqui se envuelve la excepcion PersistenciaException
            //en la excepcion de FachadaException y se lanza
            throw new FachadaException("No se puede eliminar la cancion", pe);
        }
    }

    //Peliculas

    /**
     * Obtiene una película del catálogo de películas
     *
     * @param pelicula Pelicula a obtener
     * @return La película si existe, null en caso contrario
     */
    public Pelicula obten(Pelicula pelicula) {
        //obten la pelicula
        return catalogoPeliculas.obten(pelicula);
    }

    public void agrega(Pelicula pelicula) throws FachadaException {
        Pelicula peliculaBuscada;

        //Busca la pelicula en el arreglo con la misma clave
        peliculaBuscada = catalogoPeliculas.obten(pelicula);

        //si la hay, no se agrega al arreglo
        if (peliculaBuscada != null) throw new FachadaException("Pelicula repetida");

        //Agrega la nueva pelicula al catalogo
        try {
            catalogoPeliculas.agrega(pelicula);
        } catch (PersistenciaException pe) {
            //Aqui se envuelve la excepcion PersistenciaExcepcion
            //en la excepcion FachadaExcepcion y se lanza
            throw new FachadaException("No se puede agregar la pelicula", pe);
        }
    }

    public void actualiza(Pelicula pelicula) throws FachadaException {
        //Actualiza la pelicula del catalogo
        try {
            catalogoPeliculas.actualiza(pelicula);
        } catch (PersistenciaException pe) {
            //Aqui se envuelve la excepcion PersistenciaExcepcion
            //en la excepcion FachadaExcepcion y se lanza
            throw new FachadaException("No se puede actualizar la pelicula", pe);
        }
    }

    public void elimina(Pelicula pelicula) throws FachadaException {
        //Elimina la pelicula del catalogo
        try {
            catalogoPeliculas.elimina(pelicula);
        } catch (PersistenciaException pe) {
            //Aqui se envuelve la excepcion PersistenciaExcepcion
            //en la excepcion FachadaExcepcion y se lanza
            throw new FachadaException("No se puede eliminar la pelicula", pe);
        }
    }

    //Genero

    /**
     * Obtiene un género del catálogo de géneros
     *
     * @param genero Género a obtener
     * @return El género si existe, null en caso contrario
     * @throws FachadaException Si no se puede acceder al
     *                          catálogo de géneros.
     */
    public Genero obten(Genero genero) throws FachadaException {
        //obten el genero
        return catalogoGeneros.obten(genero);
    }

    public void agrega(Genero genero) throws FachadaException {
        Genero generoBuscado;
        //Busca el genero en el arreglo con la misma clave
        generoBuscado = catalogoGeneros.obten(genero);
        //Si lo hay, no se agrega al arreglo
        if (generoBuscado != null) throw new FachadaException("Genero repetido");

        //Agrega el nuevo genero al catalogo
        try {
            catalogoGeneros.agrega(genero);
        } catch (PersistenciaException pae) {
            throw new FachadaException("No se puede agregar el genero", pae);
        }
    }

    public void actualiza(Genero genero) throws FachadaException {
        //Actualiza el genero del catalogo

        try {
            catalogoGeneros.actualiza(genero);
        } catch (PersistenciaException pae) {
            throw new FachadaException("No se puede actualizar el genero", pae);
        }
    }

    public void elimina(Genero genero) throws FachadaException {
        //Elimina el genero del catalogo

        try {
            catalogoGeneros.elimina(genero);
        } catch (PersistenciaException pae) {
            throw new FachadaException("No se puede eliminar el genero", pae);
        }
    }

    // --- CANCIONES ---
// Asumimos que los métodos en catalogoCanciones devuelven ArrayList<Cancion> o ArrayList<Medio>

    /**
     * Obtiene una lista de todas las canciones
     *
     * @return ArrayList con la lista de todas las canciones
     */
    @Override
    public ArrayList<Cancion> consultarCanciones() /* throws FachadaException */ {
        // Regresa el ArrayList con la lista de canciones
        return catalogoCanciones.listaSoloCanciones(); // Usamos el método de filtrado seguro
    }

    public ArrayList<Cancion> consultarCancionesTitulo(String titulo) {
        // Se asume que catalogoCanciones.listaTitulo() ahora devuelve ArrayList<Cancion>
        // ya sea porque sobrescribió el método o porque se filtró correctamente.
        return catalogoCanciones.listaSoloCancionesTitulo(titulo);
    }

    public ArrayList<Cancion> consultarCancionesInterprete(String interprete) {
        //Regresa el ArrayList con la lista de canciones por intérprete
        return catalogoCanciones.listaInterprete(interprete);
    }

    public ArrayList<Cancion> consultarCancionesAutor(String autor) {
        //Regresa el ArrayList con la lista de canciones por autor
        return catalogoCanciones.listaAutor(autor);
    }

    public ArrayList<Cancion> consultarCancionesGenero(String cveGenero) {
        //Regresa el ArrayList con la lista de canciones por género
        return catalogoCanciones.listaSoloCancionesGenero(cveGenero);
    }

    public ArrayList<Cancion> consultarCancionesAlbum(String album) {
        //Regresa el ArrayList con la lista de canciones por álbum
        return catalogoCanciones.listaAlbum(album);
    }

    public ArrayList<Cancion> consultarCancionesPeriodo(Periodo periodo) {
        return catalogoCanciones.listaSoloCancionesPeriodo(periodo);
    }

// --- PELÍCULAS ---
// Asumimos que los métodos en catalogoPeliculas devuelven ArrayList<Pelicula> o ArrayList<Medio>

    public ArrayList<Pelicula> consultarPeliculas() {
        // Regresa el ArrayList con la lista de películas
        return catalogoPeliculas.listaSoloPeliculas(); // Usamos el método de filtrado seguro
    }

    public ArrayList<Pelicula> consultarPeliculasTitulo(String titulo) {
        // Regresa el ArrayList con la lista de películas por título
        return catalogoPeliculas.listaSoloPeliculasTitulo(titulo);
    }

    public ArrayList<Pelicula> consultarPeliculasActor(String actor) {
        // Regresa el ArrayList con la lista de películas por actor
        return catalogoPeliculas.listaActor(actor);
    }

    public ArrayList<Pelicula> consultarPeliculasDirector(String director) {
        // Regresa el ArrayList con la lista de películas por director
        return catalogoPeliculas.listaDirector(director);
    }

    public ArrayList<Pelicula> consultarPeliculasGenero(String cveGenero) {
        // Regresa el ArrayList con la lista de películas por género
        return catalogoPeliculas.listaSoloPeliculasGenero(cveGenero);
    }

    public ArrayList<Pelicula> consultarPeliculasPeriodo(Periodo periodo) {
        // Regresa el ArrayList con la lista de películas por período
        return catalogoPeliculas.listaSoloPeliculasPeriodo(periodo);
    }

// --- GÉNEROS ---
// Asumimos que los métodos en catalogoGeneros devuelven ArrayList<Genero>

    /**
     * Obtiene una lista de todos los géneros
     *
     * @return ArrayList con la lista de todos los géneros.
     */
    public ArrayList<Genero> consultarGeneros() {
        //Regresa el ArrayList con la lista de géneros
        return catalogoGeneros.lista();
    }

    public ArrayList<Genero> consultarGenerosCanciones() {
        // Regresa el ArrayList con la lista de géneros de canciones
        return catalogoGeneros.listaMedio('C');
    }

    @Override
    public ArrayList<Genero> consultarGenerosPeliculas() /* throws FachadaException */ {
        // Regresa el ArrayList con la lista de géneros de películas
        return catalogoGeneros.listaMedio('P');
    }
}