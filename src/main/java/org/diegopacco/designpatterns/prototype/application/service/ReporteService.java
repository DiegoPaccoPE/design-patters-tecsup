package org.diegopacco.designpatterns.prototype.application.service;

import org.diegopacco.designpatterns.prototype.domain.model.ReporteBase;
import org.diegopacco.designpatterns.prototype.infrastructure.registry.ReportePrototypeRegistry;

public class ReporteService {

    public ReporteBase crearReporte(String tipo) {
        return ReportePrototypeRegistry.obtener(tipo);
    }
}
