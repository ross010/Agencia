package ec.edu.uce.interfaces;

import ec.edu.uce.excepciones.FachadaException;
import ec.edu.uce.objetosNegocio.Cancion;
import ec.edu.uce.objetosNegocio.Genero;
import ec.edu.uce.objetosNegocio.Pelicula;
import ec.edu.uce.objetosNegocio.Periodo;

import java.util.ArrayList;
import java.util.Vector;

public interface IFachada {

    public Cancion obten (Cancion cancion)throws FachadaException;

    public void agrega (Cancion cancion)throws FachadaException;
    public void actualiza(Cancion cancion)throws FachadaException;
    public void elimina (Cancion cancion)throws FachadaException;

    public Pelicula obten(Pelicula pelicula)throws FachadaException;

    public void agrega(Pelicula pelicula)throws FachadaException;
    public void actualiza(Pelicula pelicula)throws FachadaException;
    public void elimina(Pelicula pelicula)throws FachadaException;

    public Genero obten (Genero genero)throws FachadaException;

    public void agrega(Genero genero)throws FachadaException;
    public void actualiza(Genero genero)throws FachadaException;
    public void elimina(Genero genero) throws FachadaException;

    // --- Canciones ---

    // Usamos ArrayList<Cancion> para asegurar que la lista solo contenga canciones.
    public ArrayList<Cancion> consultarCanciones()throws FachadaException;
    public ArrayList<Cancion> consultarCancionesTitulo(String titulo)throws FachadaException;
    public ArrayList<Cancion> consultarCancionesInterprete(String interprete)throws FachadaException;
    public ArrayList<Cancion> consultarCancionesAutor( String autor)throws FachadaException;
    public ArrayList<Cancion> consultarCancionesGenero(String cveGenero)throws FachadaException;
    public ArrayList<Cancion> consultarCancionesAlbum(String album)throws FachadaException;
    public ArrayList<Cancion> consultarCancionesPeriodo(Periodo periodo)throws FachadaException;

    // --- Peliculas ---

    // Usamos ArrayList<Pelicula> para asegurar que la lista solo contenga películas.
    public ArrayList<Pelicula> consultarPeliculas()throws FachadaException;
    public ArrayList<Pelicula> consultarPeliculasTitulo(String titulo)throws FachadaException;
    public ArrayList<Pelicula> consultarPeliculasActor(String actor)throws FachadaException;
    public ArrayList<Pelicula> consultarPeliculasDirector(String director)throws FachadaException;
    public ArrayList<Pelicula> consultarPeliculasGenero(String cveGenero)throws FachadaException;
    public ArrayList<Pelicula> consultarPeliculasPeriodo(Periodo periodo)throws FachadaException;

    // --- Géneros ---

    // Usamos ArrayList<Genero> para asegurar que la lista solo contenga géneros.
    public ArrayList<Genero> consultarGeneros()throws FachadaException;
    public ArrayList<Genero> consultarGenerosCanciones()throws FachadaException;
    public ArrayList<Genero> consultarGenerosPeliculas()throws FachadaException;
}


