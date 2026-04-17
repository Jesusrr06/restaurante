/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jrrrestaurante;

/**
 *
 * @author dam1
 */
public class Bebida extends ProductoCarta {

    public Bebida(String codigo, String nombre, String formato) {

        super(codigo, nombre, formato);// Copa, Jarra, Botella

    }

    @Override
    public float precio() {

        switch (this.getNombre()) {
            case "Copa":
                return 2.5f ;
            case "Jarra":
                return 5.5f;
            case "Botella":
                return 3.5f;
            default:
                break;
        }
        return 0;
    }

   



}
