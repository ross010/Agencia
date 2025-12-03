package ec.edu.uce.objetosNegocio;

public class Genero {
    private String cveGenero;
    private String nombre;
    private char tipoMedio;

    public Genero(String cveGenero, String nombre, char tipoMedio) {
        this.cveGenero = cveGenero;
        this.nombre = nombre;
        this.tipoMedio = tipoMedio;
    }

    /**
     * Constructor que inicializa el atributo cveGenero
     * @param cveGenero Clave del género de la canción y película
     */
    public Genero(String cveGenero) {
        this(cveGenero, null, ' ');
    }

    // metodos

    public String getCveGenero() {
        return cveGenero;
    }

    public void setCveGenero(String cveGenero) {
        this.cveGenero = cveGenero;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public char getTipoMedio() {
        return tipoMedio;
    }

    public void setTipoMedio(char tipoMedio) {
        this.tipoMedio = tipoMedio;
    }

    /**
     * Este método compara este genero con el objeto del parámetro
     * @param obj Objeto contra el que se compara este genero
     * @return Veradero si el objeto del parámetro es de la clase Genero
     * y ambos tienen la misma clave, falso en caso contrario.
     */

    @Override
    public boolean equals(Object obj) {
        //Si el parametros es nulo regreesa falso
        if (obj==null){
            return false;
        }
        //Si el parametro no es de la clase Genero regresa falso
        if (getClass()!=obj.getClass()){
            return false;
        }
        final Genero other=(Genero) obj;
        //Regresa verdadero si las dos clases son iguales, falso caso contrario
        if ((this.cveGenero==null)? (other.cveGenero !=null):
                !this.cveGenero.equals(other.cveGenero)){
            return false;
        }
        return true;
    }

    /**
     * Regresa el codigo hash asociado a una instancia de esta clase. El
     * codigo hash es el mismo entero para dos generos que son iguales
     * bajo el metodo equals().
     * @return El codigo hash asociado a una instancia de esta clase
     */

    @Override
    public int hashCode() {
        int hash =7;
        //Calculael codigo hash para este genero en funcion del
        //codigo hash de la clave
        hash=71*hash+(this.cveGenero !=null? this.cveGenero.hashCode():0);
        return hash;
    }

    /**
     *Genera una cadena con la representación de esta clase
     *@return Una cadena con la representación de esta clase
     */

    @Override
    public String toString() {
        return "--- GENERO ---\n" +
                "  Código: " + cveGenero + " | Nombre: " + nombre + " | Medio: " + tipoMedio + "\n"; // <-- Añade \n al final
    }
}
