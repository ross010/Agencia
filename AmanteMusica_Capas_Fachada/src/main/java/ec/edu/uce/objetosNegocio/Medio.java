package ec.edu.uce.objetosNegocio;

import ec.edu.uce.objetosServicio.Fecha;

public class Medio { protected String clave;
    protected String titulo;
    protected Genero genero;
    protected int duracion;
    protected Fecha fecha;

    /**
     * Constructor que inicializa los atributos de la clase
     * @param clave Clave de la canción o película
     * @param titulo Título de la canción o película
     * @param genero Género de la canción o película
     * @param duracion Duración de la canción o película
     * @param fecha Fecha de liberación de la canción o película
     */

    public Medio(String clave, String titulo, Genero genero, int duracion, Fecha fecha){
        this.clave=clave;
        this.titulo=titulo;
        this.genero=genero;
        this. duracion=duracion;
        this.fecha=fecha;

    }

    public Medio() {
    }

    //Metodos

    public String getClave() {
        return clave;
    }
    public void setClave(String clave) {
        this.clave = clave;
    }

    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Genero getGenero() {
        return genero;
    }
    public void setGenero(Genero genero) {
        this.genero = genero;
    }

    public int getDuracion() {
        return duracion;
    }
    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public Fecha getFecha(){
        return fecha;
    }
    public void setFecha(Fecha fecha){
        this.fecha=fecha;
    }
    /**
     * Este método compara este medio con el objeto del parámetro
     * @param obj Objeto contra el que se compara este medio
     * @return Veradero si el objeto del parámetro es de la clase Medio
     * y ambos tienen la misma clave, falso en caso contrario.
     */

    @Override
    public boolean equals(Object obj) {
        // Si el paametri es nulo regresa falso
        if (obj ==null){
            return false;
        }
        //Si el parametro no es de la clase Medio regresa falso
        if (getClass()!=obj.getClass()){
            return false;
        }
        final Medio other=(Medio)obj;
        //Regresa el verdadero si las dos clasves son iguales, falso en caso contrario
        if ((this.clave==null)?(other.clave!=null):
                !this.clave.equals(other.clave)){
            return false;
        }
        return true;
    }

    /**
     * Regresa el codigo hash asociado a una instancia de esta clase. El
     * codigo hash es el mismo entero para dos medios que son iguales
     * bajo el metodo equals().
     * @return El codigo hash asociado a una instancia de esta clase
     */

    @Override
    public int hashCode() {
        int hash = 5;
        //Calcula el codigo has paa este medio en funcion del codigo hash de la clave
        hash = 47 * hash + (this.clave != null ? this.clave.hashCode():0);
        return hash;
    }
    /**
     *
     *
     Genera una cadena con la representación de esta clase
     @return Una cadena con la representación de esta clase
     */

    @Override
    public String toString() {
        return clave+", "+titulo+", "+genero.getNombre()+", "+duracion+", "+fecha;
    }
}
