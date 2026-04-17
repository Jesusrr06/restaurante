/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jrrrestaurante;

/**
 *
 * @author dam1
 */
public class Comida extends ProductoCarta {

    public Comida(String codigo, String nombre, String formato) {
        super(codigo, nombre, formato);//: Tapa, Media, Racion.
    }

    @Override
    public float precio() {
switch (this.getNombre()) {
            case "Tapa":
                return 3.5f ;
            case "Media":
                return 8;
            case "Racion":
                return 15;
            default:
                break;
        }
        return 0;
    }



}
