/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jrrrestaurante;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author dam1
 */
public class Mesa {

    private static ArrayList<ProductoCarta> carta;

    private int numero;
    private int comensales;
    private ArrayList<Comanda> comandas;

    public Mesa(int numero, int comensales) {
        this.numero = numero;
        this.comensales = comensales;
        this.comandas = new ArrayList<>();
    }

    private static void cargarFicheroCarta() {

    }

    private static void verCarta() {
    }

    private void cargarComanda() {

        String comanda = ES.leerCadena("Introduzca su comanda");
        File fih;
        Scanner sc;
        try {
            fih = new File("mesa" + comanda + "txt");

            sc = new Scanner(fih);

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    private boolean insertaComanda(Comanda pedido) {
        return this.comandas.contains(pedido.getCodigo());

    }

    private ProductoCarta buscaPedido(String codigo) {

        return null;

    }

    private float precioComanda(Comanda pedido) {
        return 0;
    }

    private float precioTotal() {
int total=0;
        for (Comanda c : comandas) 
             if(carta.contains(c.getCodigo())){
                 for (int i = c.getCantidad(); i !=0; i--) {
                     
                 }
             }
        
 {
        
        return 0;

    }
    }

    private void verComanda() {
        for (Comanda c : comandas) {
            System.out.println(c.toString());
        }
    }

    private void ticket() {

    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Mesa{");
        sb.append("").append(numero);
        sb.append("").append(comensales);
        sb.append("").append(comandas);

        return sb.toString();
    }
}
