package com.example;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        CamionDeReparto camion = new CamionDeReparto("CAM01", 80, 1000, true);
        BuqueCarga buque = new BuqueCarga("BUQ01", 90, 5000, 50);

        camion.setCombustible(-20);
        System.out.println("Combustible del camión: " + camion.getCombustible());

        ArrayList<Transporte> flota = new ArrayList<>();

        flota.add(camion);
        flota.add(buque);

        for (Transporte t : flota) {
            t.viajar(50);
            System.out.println("Combustible restante: " + t.getCombustible());
        }

        buque.atracarEnPuerto();
    }
}