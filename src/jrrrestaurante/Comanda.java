/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jrrrestaurante;

/**
 *
 * @author dam1
 */
public class Comanda {
  private  String codigo;
  private  String cantidad;

    public Comanda(String codigo, String cantidad) {
        this.codigo = codigo;
        this.cantidad = cantidad;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getCantidad() {
        return cantidad;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Comanda{");
        sb.append("codigo=").append(codigo);
        sb.append(", cantidad=").append(cantidad);
        sb.append('}');
        return sb.toString();
    }
  
  
    
}
