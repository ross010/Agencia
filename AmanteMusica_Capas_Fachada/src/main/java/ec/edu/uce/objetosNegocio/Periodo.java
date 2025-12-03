package ec.edu.uce.objetosNegocio;

import ec.edu.uce.objetosServicio.Fecha;

public class Periodo {
    private Fecha fechaInicial;
    private Fecha fechaFinal;

    public Periodo(Fecha fechaInicial, Fecha fechaFinal) {
        this.fechaInicial = fechaInicial;
        this.fechaFinal = fechaFinal;
    }

    public boolean contiene(Fecha fecha) {
        return fecha.esMayorIgual(fechaInicial) && fecha.esMenorIgual(fechaFinal);
    }

    @Override
    public String toString() {
        return fechaInicial + " a " + fechaFinal;
    }
}
