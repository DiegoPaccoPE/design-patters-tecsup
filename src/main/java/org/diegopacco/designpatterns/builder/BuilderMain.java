package org.diegopacco.designpatterns.builder;

public class BuilderMain {
    public static void main(String[] args) {

        // WITHOUT BUILDER
        /* System.out.println("=== COMPUTADORA GAMER ===");

             Computer gamerPC = new Computer("Ryzen 7", "32GB", "RTX 4070", "1TB", true, true);

             System.out.println(gamerPC);

             System.out.println("=== COMPUTADORA BÁSICA ===");

             Computer basicPC = new Computer("Intel i5", "16GB", null, "512GB", false, false);

             System.out.println(basicPC); */

        // WITH BUILDER
        System.out.println("=== COMPUTADORA BÁSICA ===");

        Computer basicPC = new Computer.Builder("Intel i5", "16GB")
                .ssd("512GB")
                .build();

        System.out.println(basicPC);

        System.out.println("=== COMPUTADORA GAMER ===");

        Computer gamerPC = new Computer.Builder("Ryzen 7", "32GB")
                .gpu("RTX 4070")
                .ssd("1TB")
                .rgb(true)
                .liquidCooling(true)
                .build();

        System.out.println(gamerPC);
    }
}
