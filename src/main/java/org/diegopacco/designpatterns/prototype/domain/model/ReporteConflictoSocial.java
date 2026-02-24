package org.diegopacco.designpatterns.prototype.domain.model;

public class ReporteConflictoSocial extends ReporteBase {


    private String nivelConflicto;

    public ReporteConflictoSocial() {}

    public ReporteConflictoSocial(ReporteConflictoSocial reporte) {
        super(reporte);
        this.nivelConflicto = reporte.nivelConflicto;
    }

    @Override
    public ReporteBase clonar() {
        return new ReporteConflictoSocial(this);
    }
}
