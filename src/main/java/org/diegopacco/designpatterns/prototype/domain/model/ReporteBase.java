package org.diegopacco.designpatterns.prototype.domain.model;

import org.diegopacco.designpatterns.prototype.domain.prototype.IPrototype;

public abstract class ReporteBase implements IPrototype<ReporteBase> {

    protected String titulo;
    protected String encabezado;
    protected String piePagina;
    protected String logo;

    public ReporteBase() {}

    public ReporteBase(ReporteBase reporte) {
        this.titulo = reporte.titulo;
        this.encabezado = reporte.encabezado;
        this.piePagina = reporte.piePagina;
        this.logo = reporte.logo;
    }

    public void mostrar() {
        System.out.println("Titulo: " + titulo);
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
}
