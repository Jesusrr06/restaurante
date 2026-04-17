/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jrrrestaurante;

/**
 *
 * @author dam1
 */
public abstract class ProductoCarta {

    private String codigo;
    private String nombre;
    private String formato;

    public ProductoCarta(String codigo, String nombre, String formato) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.formato = formato;
    }

 
    
   abstract public float precio();
   
    @Override
   public boolean equals(Object o){

                ProductoCarta other = (ProductoCarta) o;

       return this.codigo.equals(other.codigo);
   }

    public String getCodigo() {
        return codigo;
    }

 

    public String getNombre() {
        return nombre;
    }

   

    public String getFormato() {
        return formato;
    }

   

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
       
        sb.append("").append(codigo);
        sb.append("").append(nombre);
        sb.append("").append(formato);
        
        return sb.toString();
    }
   
}
