/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.navegador_g1;
import java.util.Stack;
/**
 *
 * @author Calavera
 */
public class Pagina {
    private String actual;
    private Stack<String> adelante;
    private Stack<String> atras;

    public Pagina(String actual) {
        this.actual = actual;
        adelante = new Stack<>();
        atras = new Stack<>();
    }

    public boolean navegarAdelante() {
        if (adelante.isEmpty()) {
            return false;
        } else {
            atras.push(actual);
            actual = adelante.peek();
            adelante.pop();
            return true;
        }

    }

    public boolean navegarAtras() {
        if (atras.isEmpty()) {
            return false;
        } else {
            adelante.push(actual);
            actual = atras.peek();
            atras.pop();
            return true;
        }
    }
}
