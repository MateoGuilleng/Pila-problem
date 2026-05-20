package co.edu.udistrital.controller;

import co.edu.udistrital.model.Pila;
import co.edu.udistrital.view.Vista;

public class Controller {


    private Vista vista;

    public Controller() {

        this.vista = null;
    }

    public void run() {
 
        vista = new Vista();
        equilibrarSimbolos();
    }

    private void equilibrarSimbolos() {
        vista.mostrarMensaje("\n Equilibrado de Símbolos");

        String expresion = "{[()]}";
        Pila<Character> pilaDeCaracteres = new Pila<>();
        boolean error = false;
        String mensajeError = "";

        vista.mostrarMensaje("Expresión: " + expresion);

        for (int i = 0; i < expresion.length(); i++) {
            char c = expresion.charAt(i);

            if (c == '(' || c == '[' || c == '{') {
                pilaDeCaracteres.push(c);
                vista.mostrarMensaje("Push '" + c + "'");

            } else if (c == ')' || c == ']' || c == '}') {

                if (pilaDeCaracteres.estaVacia()) {
                    mensajeError = "Error en posición " + i
                            + ": cierre '" + c + "' sin apertura.";
                    error = true;
                    break;
                }

                char cima = pilaDeCaracteres.cima();
                if ((cima == '(' && c == ')')
                        || (cima == '[' && c == ']')
                        || (cima == '{' && c == '}')) {
                    pilaDeCaracteres.pop();
                    vista.mostrarMensaje("Pop  '" + cima + "' al encontrar '" + c + "'");
                } else {
                    mensajeError = "Error en posición " + i
                            + ": se esperaba cierre de '" + cima
                            + "' pero se encontró '" + c + "'.";
                    error = true;
                    break;
                }
            }
        }

        if (!error && !pilaDeCaracteres.estaVacia()) {
            mensajeError = "Error: quedan aperturas sin cerrar"
                    + " (última: '" + pilaDeCaracteres.cima() + "').";
            error = true;
        }

        if (error) {
            vista.mostrarMensaje("Resultado: NO equilibrada. " + mensajeError);
        } else {
            vista.mostrarMensaje("Resultado: expresión EQUILIBRADA.");
        }
    }
}
