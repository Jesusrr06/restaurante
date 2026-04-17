/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jrrrestaurante;

/**
 *
 * @author dam1
 */
public class Postre extends ProductoCarta {

    public Postre(String codigo, String nombre, String formato) {
        super(codigo, nombre, formato);
    }
    

    @Override
    public float precio() {
switch (this.getNombre()) {
            case "Porcion":
                return 6 ;
            case "Tarrina":
                return 4.5f;
            case "Taza":
                return 2;
            default:
                break;
        }
        return 0;
    }
    
}
