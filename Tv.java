/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tarea.pkg2;

/**
 *
 * @author BOBNETWORKS-SOPORTE
 */
public class Tv {

    // Atributos
    String marca;
    int pulgadas;
    boolean encendido;
    int volumen;

    // Métodos
    public void encender() {
        System.out.println("la tv se está encendiendo");
        encendido = true;
    }

    public void apagar() {
        System.out.println("la tv se está apagando");
        encendido = false;
    }

    public void subirVolumen() {
        System.out.println("subiendo el volumen");
        volumen++;
    }

    public void bajarVolumen() {
        System.out.println("bajando el volumen");
        volumen--;
    }
}

