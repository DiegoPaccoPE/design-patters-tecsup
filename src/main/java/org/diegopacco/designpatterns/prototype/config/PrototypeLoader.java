package org.diegopacco.designpatterns.prototype.config;

import org.diegopacco.designpatterns.prototype.domain.model.ReporteConflictoSocial;
import org.diegopacco.designpatterns.prototype.domain.model.ReporteRiesgo;
import org.diegopacco.designpatterns.prototype.infrastructure.registry.ReportePrototypeRegistry;

public class PrototypeLoader {

    public static void cargarPrototipos() {

        ReporteConflictoSocial conflicto = new ReporteConflictoSocial();
        conflicto.setTitulo("Reporte Conflicto Social");

        ReporteRiesgo riesgo = new ReporteRiesgo();
        riesgo.setTitulo("Reporte Riesgo");

        ReportePrototypeRegistry.registrar("conflicto", conflicto);
        ReportePrototypeRegistry.registrar("riesgo", riesgo);
    }
}
