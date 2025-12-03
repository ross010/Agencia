package ec.edu.uce.persistencia;

import ec.edu.uce.objetosNegocio.Periodo;
import ec.edu.uce.excepciones.PersistenciaException;
import ec.edu.uce.objetosNegocio.Medio;

import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

public class Medios {

    protected ArrayList<Medio> medios;

    /**
     * Constructor por defecto. Inicializa la colección de medios
     * usando ArrayList.
     */
    public Medios() {
        this.medios = new ArrayList<>();
    }

    public Medios(int capacidadInicial) {
        medios = new ArrayList<>(capacidadInicial);
    }

    /**
     * Busca la posición (índice) de un medio dentro de la colección.
     * @param medio El objeto Medio a buscar (la clave debe coincidir).
     * @return La posición (índice) del medio si se encuentra, o -1 en caso contrario.
     * @implNote Este método aprovecha la implementación nativa {@code ArrayList.indexOf()},
     * que es más eficiente que un bucle manual, siempre que la clase Medio
     * tenga su método bien implementado.
     */
    public int indice(Medio medio) {
        // [Explicación: List.indexOf() es el método nativo para buscar un elemento.]
        return medios.indexOf(medio);
    }

    /**
     * Recupera un objeto Medio de la colección basándose en su clave.
     * @param medio Objeto Medio que contiene la clave del medio a obtener.
     * @return El objeto Medio encontrado, o {@code null} si no existe.
     */
    public Medio obten(Medio medio) {
        int pos = indice(medio);

        // ArrayList.get(pos) para acceder al elemento en la posición.
        if(pos >= 0) return medios.get(pos);

        return null;
    }

    /**
     * Agrega un medio a la lista de medios.
     * @param medio Medio a agregar.
     * @throws PersistenciaException (Se mantiene la cláusula por compatibilidad).
     * @implNote {@code ArrayList.add()} gestiona el crecimiento dinámicamente,
     * eliminando la necesidad de verificar la capacidad máxima ("Arreglo lleno").
     */
    public void agrega(Medio medio) throws PersistenciaException {
        //ArrayList se encarga de dimensionar y añadir el elemento.]
        medios.add(medio);
    }

    /**
     * Actualiza el medio de la lista que coincida con el medio del parametro.
     * @param medio Medio a actualizar.
     * @throws PersistenciaException Si el medio no existe.
     */
    public void actualiza(Medio medio) throws PersistenciaException  {
        int pos;

        pos = indice(medio);

        // Mensaje de error si la clave no se encuentra.
        if(pos < 0) throw new PersistenciaException("Medio inexistente: La clave no se encontró para actualizar.");

        //Usamos ArrayList.set(index, element) para reemplazar el elemento existente.]
        medios.set(pos, medio);
    }

    /**
     * Elimina el medio de la lista que coincida con el medio del parametro.
     * @param medio Medio a eliminar.
     * @throws PersistenciaException Si el medio no existe.
     */
    public void elimina(Medio medio) throws PersistenciaException  {
        int pos;

        pos = indice(medio);

        if(pos < 0) throw
                new PersistenciaException("La Canción o Película a eliminar no existe.");

        //ArrayList.remove(index) elimina el elemento y reubica los demás automáticamente. Esto reemplaza el método 'empaca'.]
        medios.remove(pos);
    }

    // Métodos de Listado

    /**
     * Regresa la lista de todos los medios.
     *
     * @return Una ArrayList<Medio> que contiene todos los medios.
     */
    public ArrayList<Medio> lista() {
        // Retornamos una copia de ArrayList para evitar modificaciones externas.]
        return new ArrayList<>(medios);
    }

    /**
     * Regresa la lista de los medios del mismo título que el parámetro
     * @param titulo Título de los medios a listar
     * @return Una ArrayList<Medio> con los medios del mismo título que el parámetro.
     */
    public ArrayList<Medio> listaTitulo(String titulo) {
        // La variable local se mantiene como List<Medio> por la buena práctica
        // de declarar usando la interfaz, pero se inicializa como ArrayList.
        List<Medio> lista = new ArrayList<>();

        for(int i = 0; i < medios.size(); i++) {
            if(titulo.equals(medios.get(i).getTitulo()))
                lista.add(medios.get(i));
        }

        //Convertimos la lista de resultado a ArrayList para el retorno.]
        return (ArrayList<Medio>) lista;
    }

    /**
     * Crea la lista de los medios del mismo género que el parámetro
     * @param cveGenero Clave del género de los medios a listar
     * @return Una {@code ArrayList<Medio>} con los medios del mismo género.
     */
    public ArrayList<Medio> listaGenero(String cveGenero) {
        List<Medio> lista = new ArrayList<>();

        for(int i = 0; i < medios.size(); i++) {
            if(cveGenero.equals(medios.get(i).getGenero().getCveGenero()))
                lista.add(medios.get(i));
        }

        return (ArrayList<Medio>) lista;
    }

    /**
     * Crea la lista de los medios del mismo periodo que el parámetro
     * @param periodo Periodo de los medios a listar
     * @return Una {@code ArrayList<Medio>} con los medios del mismo periodo.
     */
    public ArrayList<Medio> listaPeriodo(Periodo periodo) {
        List<Medio> lista = new ArrayList<>();

        for(int i = 0; i < medios.size(); i++) {
            if(periodo.contiene(medios.get(i).getFecha()))
                lista.add(medios.get(i));
        }

        return (ArrayList<Medio>) lista;
    }

    public ArrayList<Medio> listaCanciones() {
        ArrayList<Medio> listaCanciones = new ArrayList<>();

        // Recorremos el ArrayList principal que contiene Canciones y Películas
        for (Medio medio : medios) {
            // Usamos instanceof para identificar y extraer solo las Canciones.
            if (medio instanceof ec.edu.uce.objetosNegocio.Cancion) {
                listaCanciones.add(medio);
            }
        }
        return listaCanciones;
    }

    /**
     * Filtra el catálogo interno para devolver solo los objetos de tipo Pelicula.
     * @return Un ArrayList<Medio> que contiene solo las Películas.
     */
    public ArrayList<Medio> listaPeliculas() {
        ArrayList<Medio> listaPeliculas = new ArrayList<>();

        // Recorremos el ArrayList principal
        for (Medio medio : medios) {
            // Usamos instanceof para identificar y extraer solo las Películas.
            if (medio instanceof ec.edu.uce.objetosNegocio.Pelicula) {
                listaPeliculas.add(medio);
            }
        }
        return listaPeliculas;
    }

    public void mostrarCatalogo() {

        // 1. Llamada a métodos existentes para obtener las listas filtradas
        // [Explicación: Llama a un método que filtra y devuelve solo las canciones del ArrayList interno.]
        ArrayList<Medio> canciones = listaCanciones();

        // [Explicación: Llama a un método que filtra y devuelve solo las películas del ArrayList interno.]
        ArrayList<Medio> peliculas = listaPeliculas();


        System.out.println("\n--- CATÁLOGO DE MEDIOS ---");

        // Verificamos si la lista total está vacía (asumiendo que lista() existe o sumando las tallas).
        if (canciones.isEmpty() && peliculas.isEmpty()) {
            System.out.println("El catálogo está completamente vacío. No hay registros para mostrar.");
            System.out.println("----------------------------------------------------\n");
            return;
        }

        // 2. Impresión de Canciones
        System.out.println("\n===== CANCIONES (" + canciones.size() + " registros)  =====");
        if (canciones.isEmpty()) {
            System.out.println("No hay Canciones registradas en este momento.");
        } else {
            for (Medio cancion : canciones) {
                System.out.println(cancion.toString());
            }
        }

        // 3. Impresión de Películas
        System.out.println("\n===== PELÍCULAS (" + peliculas.size() + " registros) =====");
        if (peliculas.isEmpty()) {
            System.out.println("No hay Películas registradas en este momento.");
        } else {
            for (Medio pelicula : peliculas) {
                System.out.println(pelicula.toString());
            }
        }
        System.out.println("\n----------------- FIN DEL REPORTE -------------------\n");
    }

}
