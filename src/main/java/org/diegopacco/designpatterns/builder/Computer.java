package org.diegopacco.designpatterns.builder;

public class Computer {

    // Atributos
    private String cpu;
    private String ram;
    private String gpu;
    private String ssd;
    private boolean rgb;
    private boolean liquidCooling;

    // Constructor privado
    private Computer(Builder builder) {
        this.cpu = builder.cpu;
        this.ram = builder.ram;
        this.gpu = builder.gpu;
        this.ssd = builder.ssd;
        this.rgb = builder.rgb;
        this.liquidCooling = builder.liquidCooling;
    }

    // toString para mostrar en consola
    @Override
    public String toString() {
        return "Computadora configurada:\n" +
                "CPU: " + cpu + "\n" +
                "RAM: " + ram + "\n" +
                "GPU: " + (gpu != null ? gpu : "No incluida") + "\n" +
                "SSD: " + (ssd != null ? ssd : "No incluido") + "\n" +
                "RGB: " + (rgb ? "Sí" : "No") + "\n" +
                "Refrigeración líquida: " + (liquidCooling ? "Sí" : "No") + "\n";
    }

    // Builder
    public static class Builder {

        // Obligatorios
        private String cpu;
        private String ram;

        // Opcionales
        private String gpu;
        private String ssd;
        private boolean rgb;
        private boolean liquidCooling;

        // Constructor del Builder con obligatorios
        public Builder(String cpu, String ram) {
            this.cpu = cpu;
            this.ram = ram;
        }

        public Builder gpu(String gpu) {
            this.gpu = gpu;
            return this;
        }

        public Builder ssd(String ssd) {
            this.ssd = ssd;
            return this;
        }

        public Builder rgb(boolean rgb) {
            this.rgb = rgb;
            return this;
        }

        public Builder liquidCooling(boolean liquidCooling) {
            this.liquidCooling = liquidCooling;
            return this;
        }

        public Computer build() {

            // Validación simple
            if (cpu == null || ram == null) {
                throw new IllegalStateException("CPU y RAM son obligatorios");
            }

            return new Computer(this);
        }
    }
}
