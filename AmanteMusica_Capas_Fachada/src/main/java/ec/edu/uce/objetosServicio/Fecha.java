package ec.edu.uce.objetosServicio;

public class Fecha {
    private int dia;
    private int mes;
    private int anio;

    public Fecha(int dia, int mes, int anio) {
        this.dia = dia;
        this.mes = mes;
        this.anio = anio;
    }

    public int getAnio() { return anio; }

    @Override
    public String toString() {
        return dia + "/" + mes + "/" + anio;
    }

    // Estos métodos ayudan a saber si una fecha es mayor o menor que otra
    public boolean esMayorIgual(Fecha f) {
        if (this.anio > f.anio) return true;
        if (this.anio == f.anio && this.mes > f.mes) return true;
        return this.anio == f.anio && this.mes == f.mes && this.dia >= f.dia;
    }

    public boolean esMenorIgual(Fecha f) {
        if (this.anio < f.anio) return true;
        if (this.anio == f.anio && this.mes < f.mes) return true;
        return this.anio == f.anio && this.mes == f.mes && this.dia <= f.dia;
    }
}