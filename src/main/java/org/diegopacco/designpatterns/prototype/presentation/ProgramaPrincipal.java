package org.diegopacco.designpatterns.prototype.presentation;

import org.diegopacco.designpatterns.prototype.application.service.ReporteService;
import org.diegopacco.designpatterns.prototype.config.PrototypeLoader;
import org.diegopacco.designpatterns.prototype.domain.model.ReporteBase;

public class ProgramaPrincipal {

    public static void main(String[] args) {

        PrototypeLoader.cargarPrototipos();

        ReporteService service = new ReporteService();

        ReporteBase reporte = service.crearReporte("conflicto");
        reporte.mostrar();

        ReporteBase reporte2 = service.crearReporte("riesgo");
        reporte2.mostrar();
    }
}
