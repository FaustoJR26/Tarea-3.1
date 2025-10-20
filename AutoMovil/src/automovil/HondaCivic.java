/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package automovil;

/**
 *
 * @author Junio
 */
public class HondaCivic extends AutoMovil {

    // Constructor
    public HondaCivic() {
        System.out.println("Constructor de HondaCivic");
    }

    // Sobrescritura de metodos
    @Override
    public void encender() {
        System.out.println("El Honda Civic se enciende con boton de arranque.");
    }

    @Override
    public void acelerar() {
        System.out.println("El Honda Civic acelera suavemente con su motor turbo.");
    }
}
