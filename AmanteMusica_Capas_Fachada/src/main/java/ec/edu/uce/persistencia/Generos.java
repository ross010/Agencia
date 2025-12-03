package ec.edu.uce.persistencia;
import ec.edu.uce.excepciones.PersistenciaException;
import ec.edu.uce.objetosNegocio.Genero;

import java.util.ArrayList;
import java.util.Vector;

public class Generos{
    protected ArrayList<Genero> listaGeneros;

    /**
     * Constructor. Inicializa la colección de géneros como un ArrayList.
     * @param tamCatalogo (Se ignora el tamaño, ya que ArrayList es dinámico).
     */
    public Generos(int tamCatalogo) {
        this.listaGeneros = new ArrayList<>(tamCatalogo); // Inicializamos con capacidad inicial
    }

    /**
     * Busca la posición (índice) de un género dentro de la colección.
     * @param genero El objeto Genero a buscar (la clave debe coincidir).
     * @return La posición (índice) del género si se encuentra, o -1 en caso contrario.
     * @implNote Utiliza el método ArrayList.indexOf(), que es más eficiente.
     */
    public int indice(Genero genero) {
        // ArrayList.indexOf() es el método para buscar un elemento
        return listaGeneros.indexOf(genero);
    }

    /**
     * Regresa el genero de la colección que coincida con el genero del parametro.
     * @param genero Genero con la clave del genero a regresar
     * @return El genero encontrado, o {@code null} si no existe.
     */
    public Genero obten(Genero genero) {
        int pos = indice(genero);

        // Se usa List.get(pos) para acceder al elemento.
        if(pos >= 0) return listaGeneros.get(pos);

        return null;
    }

    /**
     * Agrega un nuevo género a la colección.
     * @param genero Genero a agregar.
     * @throws PersistenciaException (Se mantiene la cláusula por compatibilidad).
     * @implNote {@code ArrayList.add()} gestiona el crecimiento dinámicamente,
     * eliminando la verificación de 'Arreglo lleno'.
     */
    public void agrega(Genero genero) throws PersistenciaException {
        // El método add() agrega el elemento al final de la lista.
        listaGeneros.add(genero);
    }

    /**
     * Actualiza un género existente en la colección.
     * @param genero El objeto Genero con los datos actualizados. La clave debe coincidir.
     * @throws PersistenciaException Si la clave del género no se encuentra.
     */
    public void actualiza(Genero genero) throws PersistenciaException  {
        int pos;

        pos = indice(genero);

        if(pos < 0) throw new PersistenciaException("Género inexistente: La clave no se encontró para actualizar.");
        // Usamos List.set(index, element) para reemplazar el elemento existente.
        listaGeneros.set(pos, genero);
    }

    /**
     * Elimina un género de la colección basándose en su clave.
     * @param genero Objeto Genero con la clave del género a eliminar.
     * @throws PersistenciaException Si la clave del género no se encuentra.
     */
    public void elimina(Genero genero) throws PersistenciaException  {
        int pos;

        pos = indice(genero);

        if(pos < 0) throw
                new PersistenciaException("El Género a eliminar no existe.");

        //ArrayList.remove(index) elimina el elemento y reubica los demás automáticamente, reemplazando 'empaca'.
        listaGeneros.remove(pos);
    }

    // Métodos de Listado
    /**
     * Regresa una lista de todos los géneros.
     * @return Una ArrayList<Genero> que contiene todos los géneros.
     */
    public ArrayList<Genero> lista() {
        // Retornamos una copia de ArrayList para proteger la lista interna.
        return new ArrayList<>(listaGeneros);
    }

    /**
     * Crea la lista de los géneros del mismo tipo de medio que el parámetro.
     * @param tipoMedio Tipo del medio de los géneros a listar.
     * @return Una ArrayList<Genero> con los géneros del mismo tipo de medio.
     */
    public ArrayList<Genero> listaMedio(char tipoMedio) {
        ArrayList<Genero> lista = new ArrayList<>();

        // Usamos el bucle for-each mejorado para iterar de manera limpia.
        for(Genero genero : listaGeneros) {
            // Si es el medio especificado
            if(tipoMedio == genero.getTipoMedio())
                // Agrega el género a la lista
                lista.add(genero);
        }
        return lista;
    }

    /**
     * Muestra en la consola todos los géneros contenidos en el catálogo.
     * Itera sobre el ArrayList interno e imprime la representación en cadena
     * (toString()) de cada objeto Genero.
     */
    public void mostrarGeneros() {
        // [Explicación: Encabezado claro para la salida del catálogo.]
        System.out.println("\n--- 🧾 CATÁLOGO COMPLETO DE GÉNEROS 🧾 ---");

        // Verificamos si la lista está vacía.
        if (listaGeneros.isEmpty()) {
            System.out.println("El catálogo de géneros está vacío. No hay registros para mostrar.");
            System.out.println("----------------------------------------\n");
            return;
        }

        // Usamos un bucle for-each simple para iterar sobre el ArrayList.
        for (Genero genero : listaGeneros) {
            // Al imprimir el objeto Genero, se invoca automáticamente
            System.out.println(genero.toString());
        }
        System.out.println("----------------------------------------\n");
    }
}
