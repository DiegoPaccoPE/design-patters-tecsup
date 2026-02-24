package org.diegopacco.designpatterns.prototype.domain.model;

public class ReporteRiesgo extends ReporteBase {

    //public String titulo;
    private String tipoRiesgo;

    public ReporteRiesgo() {}

    public ReporteRiesgo(ReporteRiesgo reporte) {
        super(reporte);
        this.tipoRiesgo = reporte.tipoRiesgo;
    }

    @Override
    public ReporteBase clonar() {
        return new ReporteRiesgo(this);
    }
}
