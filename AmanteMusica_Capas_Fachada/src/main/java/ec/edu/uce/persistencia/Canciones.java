package ec.edu.uce.persistencia;

import ec.edu.uce.objetosNegocio.Cancion;
import ec.edu.uce.objetosNegocio.Medio;
import ec.edu.uce.objetosNegocio.Periodo;

import java.util.ArrayList;
import java.util.Vector;

public class Canciones extends Medios {
    /**
     * Constructor. Inicializa la colección de la clase padre.
     * @param tamCatalogo Se mantiene por compatibilidad de firma, pero se ignora.
     * @implNote Llama al constructor sin argumentos de la clase padre Medios,
     * que inicializa el ArrayList interno 'medios'.
     */
    public Canciones(int tamCatalogo) {
        // Llamamos a super() porque el constructor de Medios no acepta argumentos
        super();
    }
    /**
     * Regresa la canción de la colección cuya clave coincida con la clave
     * de la canción dado por el parámetro
     * @param cancion Canción con la clave de la canción a regresar
     * @return La canción cuya clave es igual a la clave de la canción dada por
     * el parámetro
     */
    public Cancion obten(Cancion cancion) {
        // [Explicación: Invoca el método obten() del padre para buscar en el ArrayList.]
        return (Cancion)super.obten(cancion);
    }


    /**
     * Regresa la lista de canciones con el mismo interprete que el parámetro
     * @param interprete Interprete de las canciones a listar
     * @return Una {@code ArrayList<Cancion>} con las canciones con el mismo interprete que el parámetro.
     * @implNote El método itera sobre el {@code ArrayList<Medio>} heredado y filtra por instancia.
     */
    public ArrayList<Cancion> listaInterprete(String interprete) {
        ArrayList<Cancion> lista = new ArrayList<>();

        // 2. Iteramos sobre el ArrayList 'medios' heredado del padre.
        for(Medio medio : medios) {

            // Verificamos si el elemento es realmente una Canción (Polimorfismo).
            if (medio instanceof Cancion) {
                Cancion c = (Cancion)medio; // Casteamos para acceder a métodos específicos de Cancion

                // Si es el intérprete especificado
                if(interprete.equals(c.getInterprete()))
                    lista.add(c);
            }
        }

        return lista;
    }

    /** * Regresa la lista de canciones con el mismo autor que el parámetro
     * @param autor Autor de las canciones a listar
     * @return Una {@code ArrayList<Cancion>} con las canciones con el mismo autor que el parámetro.
     */
    public ArrayList<Cancion> listaAutor(String autor) {
        ArrayList<Cancion> lista = new ArrayList<>();

        // Iteramos sobre el ArrayList 'medios' heredado.
        for(Medio medio : medios) {

            // Verificamos si es una Canción.
            if (medio instanceof Cancion) {
                Cancion c = (Cancion)medio;

                // Si es el autor especificado
                if(autor.equals(c.getAutorMusica()))
                    lista.add(c);
            }
        }
        return lista;
    }

    /**
     * Regresa la lista de canciones del mismo álbum que el parámetro
     * @param album Álbum de las canciones a listar
     * @return Una {@code ArrayList<Cancion>} con las canciones del mismo álbum.
     */
    public ArrayList<Cancion> listaAlbum(String album) {
        ArrayList<Cancion> lista = new ArrayList<>();

        // Iteramos sobre el ArrayList 'medios' heredado.
        for(Medio medio : medios) {

            // Verificamos si es una Canción.
            if (medio instanceof Cancion) {
                Cancion c = (Cancion)medio;

                // Si es el álbum especificado
                if(album.equals(c.getAlbum()))
                    lista.add(c);
            }
        }

        return lista;
    }

    /**
     * Filtra la colección de medios heredada para devolver solo los objetos Cancion.
     * Este método garantiza la seguridad de tipos para el usuario.
     * * @return Una ArrayList<Cancion> que contiene solo las Canciones.
     */
    public ArrayList<Cancion> listaSoloCanciones() {

        // Creamos la lista específica para el resultado.
        ArrayList<Cancion> listaSoloCanciones = new ArrayList<>();

        // Recorremos la colección general 'medios' heredada del padre.
        for(Medio medio : medios) {

            // Verificación crucial: solo agregamos el objeto si es una instancia de Cancion.
            if (medio instanceof Cancion) {

                // Realizamos el casteo seguro y lo agregamos a la lista de resultados.
                listaSoloCanciones.add((Cancion)medio);
            }
        }

        return listaSoloCanciones;
    }
    public ArrayList<Cancion> listaSoloCancionesTitulo(String titulo) {

        ArrayList<Cancion> listaResultado = new ArrayList<>();

        for(Medio medio : medios) {
            if (titulo.equals(medio.getTitulo()) && (medio instanceof Cancion)) {
                listaResultado.add((Cancion)medio);
            }
        }

        return listaResultado;
    }
    public ArrayList<Cancion> listaSoloCancionesGenero(String cveGenero) {

        ArrayList<Cancion> listaResultado = new ArrayList<>();

        // Recorremos la colección general 'medios' heredada del padre.
        for(Medio medio : medios) {

            // Verificamos que sea una Cancion y que el Género coincida.
            if ((medio instanceof Cancion) && cveGenero.equals(medio.getGenero().getCveGenero())) {

                listaResultado.add((Cancion)medio);
            }
        }

        // El tipo de retorno es correcto: ArrayList<Cancion>
        return listaResultado;
    }
    public ArrayList<Cancion> listaSoloCancionesPeriodo(Periodo periodo) {

        ArrayList<Cancion> listaResultado = new ArrayList<>();

        // Recorremos la colección general 'medios' heredada del padre.
        for(Medio medio : medios) {

            // Verificación dual:
            // 1. Es una Cancion.
            // 2. El período contiene la fecha de publicación de la Canción.
            // *** ASUMO: medio.getFecha() es el método para obtener la Fecha de publicación. ***
            if ((medio instanceof Cancion) && periodo.contiene(medio.getFecha())) {

                listaResultado.add((Cancion)medio);
            }
        }
        return listaResultado;
    }
}

