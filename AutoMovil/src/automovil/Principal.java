/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package automovil;

/**
 *
 * @author Junio
 */

public class Principal {
    public static void main(String[] args) {
        HondaCivic miAuto = new HondaCivic();
        miAuto.setMarca("Honda");
        miAuto.setModelo("Civic 2024");
        miAuto.setAño(2024);
        miAuto.setVelocidad(0);

        System.out.println("Marca: " + miAuto.getMarca());
        System.out.println("Modelo: " + miAuto.getModelo());
        System.out.println("Año: " + miAuto.getAño());

        miAuto.encender();
        miAuto.acelerar();
        miAuto.frenar();
        miAuto.apagar();
    }
}

