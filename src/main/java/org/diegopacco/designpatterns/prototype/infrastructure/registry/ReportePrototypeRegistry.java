package org.diegopacco.designpatterns.prototype.infrastructure.registry;

import org.diegopacco.designpatterns.prototype.domain.model.ReporteBase;

import java.util.HashMap;
import java.util.Map;

public class ReportePrototypeRegistry {

    private static final Map<String, ReporteBase> prototipos = new HashMap<>();

    public static void registrar(String clave, ReporteBase prototipo) {
        prototipos.put(clave, prototipo);
    }

    public static ReporteBase obtener(String clave) {
        return prototipos.get(clave).clonar();
    }
}
