package ec.edu.uce.persistencia;

import ec.edu.uce.objetosNegocio.Medio;
import ec.edu.uce.objetosNegocio.Pelicula;
import ec.edu.uce.objetosNegocio.Periodo;

import java.util.ArrayList;
import java.util.Vector;

public class Peliculas extends Medios {
    /**
     * Constructor. Inicializa la colección de la clase padre.
     * @param tamCatalogo Se mantiene por compatibilidad de firma, pero se ignora.
     * @implNote Llama al constructor sin argumentos de la clase padre Medios,
     * que inicializa el ArrayList interno 'medios'.
     */
    public Peliculas(int tamCatalogo) {
        //  Llamamos a super() porque el constructor de Medios no acepta argumentos.
        super();
    }
    /**
     * Regresa la película de la colección cuya clave coincida con la clave
     * de la película dado por el parámetro
     * @param pelicula Película con la clave de la película a regresar
     * @return La película cuya clave es igual a la clave de la película
     * dada por el parámetro
     */
    public Pelicula obten(Pelicula pelicula) {
        // [Explicación: Invoca el método obten() del padre para buscar en el ArrayList.]
        return (Pelicula)super.obten(pelicula);
    }

    /**
     * Regresa la lista de peliculas con el mismo actor que el parámetro
     * @param actor Actor de las películas a listar
     * @return Una {@code ArrayList<Pelicula>} con las películas con el mismo actor que el parámetro.
     * @implNote El método itera sobre el  ArrayList<Medio> heredado y filtra por instancia.
     */
    public ArrayList<Pelicula> listaActor(String actor) {
        ArrayList<Pelicula> lista = new ArrayList<>();

        // 2. Usamos el ArrayList 'medios' heredado del padre (Medios).
        for(int i = 0; i < medios.size(); i++) {

            // Verificamos si el elemento es realmente una Película (Polimorfismo).
            if (medios.get(i) instanceof Pelicula) {
                Pelicula p = (Pelicula)medios.get(i); // Casteamos para acceder a métodos específicos de Pelicula

                // Si es el actor especificado
                if(p.getActor1().equals(actor) || p.getActor2().equals(actor))
                    lista.add(p);
            }
        }

        return lista;
    }

    /**
     * Regresa la lista de peliculas con el mismo director que el parámetro
     * @param director Director de las películas a listar
     * @return Una {@code ArrayList<Pelicula>} con las películas con el mismo director que el parámetro.
     */
    public ArrayList<Pelicula> listaDirector(String director) {
        ArrayList<Pelicula> lista = new ArrayList<>();

        // Iteramos sobre el ArrayList 'medios' heredado.
        for(int i = 0; i < medios.size(); i++) {

            // Verificamos si es una Película (Polimorfismo).
            if (medios.get(i) instanceof Pelicula) {
                Pelicula p = (Pelicula)medios.get(i);

                // Si es el director especificado
                if(director.equals(p.getDirector()))
                    lista.add(p);
            }
        }

        return lista;
    }
    /**
     * Filtra la colección de medios heredada para devolver solo los objetos Pelicula.
     * Este método garantiza la seguridad de tipos para el usuario.
     * @return Una ArrayList<Pelicula> que contiene solo las Películas.
     */
    public ArrayList<Pelicula> listaSoloPeliculas() {

        // Creamos la lista específica para el resultado.
        ArrayList<Pelicula> listaSoloPeliculas = new ArrayList<>();

        // Recorremos la colección general 'medios' heredada del padre.
        for(Medio medio : medios) {

            // Verificación crucial: solo agregamos el objeto si es una instancia de Pelicula.
            if (medio instanceof Pelicula) {

                // Realizamos el casteo seguro y lo agregamos a la lista de resultados.
                listaSoloPeliculas.add((Pelicula)medio);
            }
        }
        return listaSoloPeliculas;
    }

    //Añadido
    public ArrayList<Pelicula> listaSoloPeliculasTitulo(String titulo) {

        ArrayList<Pelicula> listaResultado = new ArrayList<>();

        // Recorremos la colección general 'medios' heredada del padre.
        for(Medio medio : medios) {

            // Verificación dual:
            // 1. Coincide el título.
            // 2. Es una instancia de Pelicula.
            if (titulo.equals(medio.getTitulo()) && (medio instanceof Pelicula)) {

                // Casteo seguro y adición a la lista específica
                listaResultado.add((Pelicula)medio);
            }
        }
        return listaResultado;
    }

    public ArrayList<Pelicula> listaSoloPeliculasGenero(String cveGenero) {
        ArrayList<Pelicula> listaResultado = new ArrayList<>();
        for(Medio medio : medios) {
            // Verificamos que sea Pelicula y que el Género coincida.
            if ((medio instanceof Pelicula) && cveGenero.equals(medio.getGenero().getCveGenero())) {
                listaResultado.add((Pelicula)medio);
            }
        }

        return listaResultado;
    }
    public ArrayList<Pelicula> listaSoloPeliculasPeriodo(Periodo periodo) {
        ArrayList<Pelicula> listaResultado = new ArrayList<>();
        for(Medio medio : medios) {
            // Verificación dual: Es Pelicula Y la fecha está dentro del Periodo.
            // **Asegúrate de que medio.getFecha() sea el método correcto.**
            if ((medio instanceof Pelicula) && periodo.contiene(medio.getFecha())) {
                listaResultado.add((Pelicula)medio);
            }
        }
        return listaResultado;
    }
}

