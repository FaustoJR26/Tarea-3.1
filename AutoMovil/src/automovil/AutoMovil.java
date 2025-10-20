/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package automovil;

/**
 *
 * @author Junio
 */
public class AutoMovil {
    // Atributos privados (encapsulacion)
    private String marca;
    private String modelo;
    private int año;
    private double velocidad;

    // Constructor
    public AutoMovil() {
        System.out.println("Constructor de AutoMovil");
    }

    // Metodos setters y getters
    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getMarca() {
        return marca;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getModelo() {
        return modelo;
    }

    public void setAño(int año) {
        this.año = año;
    }

    public int getAño() {
        return año;
    }

    public void setVelocidad(double velocidad) {
        this.velocidad = velocidad;
    }

    public double getVelocidad() {
        return velocidad;
    }

    // Metodos
    public void encender() {
        System.out.println("El automovil esta encendido.");
    }

    public void apagar() {
        System.out.println("El automovil esta apagado.");
    }

    public void acelerar() {
        System.out.println("El automovil esta acelerando.");
    }

    public void frenar() {
        System.out.println("El automovil esta frenando.");
    }
}
