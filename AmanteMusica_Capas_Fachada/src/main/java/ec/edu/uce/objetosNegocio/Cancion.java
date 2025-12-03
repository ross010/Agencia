package ec.edu.uce.objetosNegocio;

import ec.edu.uce.objetosServicio.Fecha;

public class Cancion extends Medio {
    private String interprete;
    private String autorMusica;
    private String autorLetra;
    private String album;
    private String disquera;

    /**
     * Constructor que inicializa los atributos de la clase
     *
     * @param clave       Clave de la canción
     * @param titulo      Título de la canción
     * @param genero      Género de la canción
     * @param interprete  Intérprete de la canción
     * @param autorMusica Autor de la canción
     * @param duracion    Duración de la canción
     * @param fecha       Fecha de liberación de la canción
     */

    public Cancion(String clave, String titulo, Genero genero,
                   String interprete, String autorMusica,String autorLetra,
                   int duracion, Fecha fecha) {
        super(clave, titulo, genero, duracion, fecha);
        this.interprete = interprete;
        this.autorMusica = autorMusica;
        this.autorLetra = autorLetra;
        this.album = album;
    }


    /**
     * Constructor que inicializa el atributo clave
     * @param clave Clave de la canción
     */
    public Cancion(String clave) {
        this(clave, null, null, null, null, null, 0, null);
    }

    //Metodos

    public String getAutorMusica() {
        return autorMusica;
    }
    public void setAutorMusica(String autorMusica) {
        this.autorMusica = autorMusica;
    }
    public String getAutorLetra() {
        return autorLetra;
    }
    public void setAutorLetra(String autorLetra) {
        this.autorLetra = autorLetra;
    }

    public String getInterprete() {
        return interprete;
    }
    public void setInterprete(String interprete) {
        this.interprete = interprete;
    }

    public String getAlbum() {
        return album;
    }
    public void setAlbum(String album) {
        this.album = album;
    }

    public String getDisquera() {
        return disquera;
    }

    public void setDisquera(String disquera) {
        this.disquera = disquera;
    }

    /**
     * Genera una cadena con la representación de esta clase
     * @return Una cadena con la representación de esta clase
     */
    @Override
    public String toString() {
        return super.toString() + "\n" +
                "DETALLES DE LA CANCIÓN\n" +
                "\tIntérprete: " + interprete + "\n" +
                "\tAutor de Letra: " + autorLetra + "\n" +
                "\tAutor de Música: " + autorMusica + "\n" +
                "\tÁlbum: " + album + "\n" +
                "\tDisquera: " + disquera;
    }
}
