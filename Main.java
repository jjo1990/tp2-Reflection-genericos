package org.example;

import java.lang.reflect.*;

public class Main {
    public static void main(String[] args) throws Exception {

    Caja<String> cajaTexto = new Caja<>();
    cajaTexto.setValor("hola genericos");
    System.out.println("Caja de String:"+cajaTexto.getValor());

    Caja<Integer> cajaNumero = new Caja<>();
    cajaNumero.setValor(1);
    System.out.println("Caja de Integer:"+cajaNumero.getValor());

    }
}