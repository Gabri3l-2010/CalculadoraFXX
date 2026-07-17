package org.gabrielchiu.controller;

import javafx.geometry.Pos;
import javafx.scene.control.Label;

public class CalculadoraController {

    private String opcion1 = "";
    private String operador = "";
    private String opcion2 = "";
    private boolean calculoTerminado = false;

    public CalculadoraController() {
    }
//se añadieron las funciones
    public void procesoDeEntrada(String entrada, Label pantalla) {
        if (entrada.equals("C")) {
            opcion1 = ""; operador = ""; opcion2 = "";
            calculoTerminado = false;
            pantalla.setText("0");
            return;
        }

        if (entrada.matches("[0-9]") || entrada.equals(".")) {
            if (calculoTerminado) {
                calculoTerminado = false;
                opcion1 = entrada.equals(".") ? "0." : entrada; 
                opcion2 = ""; 
                operador = ""; 
            } else {
                if (operador.isEmpty()) {
                    if (entrada.equals(".") && opcion1.contains(".")) {
                        return;
                    }
                    if (entrada.equals(".") && opcion1.isEmpty()) {
                        opcion1 = "0";
                    }
                    opcion1 += entrada;
                } else {
                    if (entrada.equals(".") && opcion2.contains(".")) {
                        return;
                    }
                    if (entrada.equals(".") && opcion2.isEmpty()) {
                        opcion2 = "0";
                    }
                    opcion2 += entrada;
                }
            }
            actualizarPantalla(pantalla);
        } 
        else if (entrada.matches("[+\\-X/^]")) {
            if (opcion1.isEmpty()) {
                opcion1 = "0";
            }
            operador = entrada;
            calculoTerminado = false; 
            actualizarPantalla(pantalla);
        } 
        else if (entrada.equals("√")) {
            if (!opcion2.isEmpty()) {
                opcion2 = ejecutarRaiz(opcion2);
            } else if (!opcion1.isEmpty()) {
                opcion1 = ejecutarRaiz(opcion1);
                calculoTerminado = true;
            }
            actualizarPantalla(pantalla);
        }
        else if (entrada.equals("%")) {
            if (!opcion2.isEmpty()) {
                opcion2 = ejecutarPorcentaje(opcion2);
            } else if (!opcion1.isEmpty()) {
                opcion1 = ejecutarPorcentaje(opcion1);
                calculoTerminado = true;
            }
            actualizarPantalla(pantalla);
        }
        else if (entrada.equals("=")) {
            if (!opcion1.isEmpty() && !opcion2.isEmpty() && !operador.isEmpty()) {
                opcion1 = ejecutarOperacion(opcion1, opcion2, operador);
                operador = "";
                opcion2 = "";
                calculoTerminado = true;
            }
            actualizarPantalla(pantalla);
        }
    }

    private void actualizarPantalla(Label pantalla) {
        pantalla.setMaxWidth(Double.MAX_VALUE);
        pantalla.setAlignment(Pos.CENTER_RIGHT);

        if (opcion1.isEmpty() && operador.isEmpty()) {
            pantalla.setText("0");
        } else if (operador.isEmpty()) {
            pantalla.setText(opcion1);
        } else if (opcion2.isEmpty()) {
            pantalla.setText(opcion1 + " " + operador);
        } else {
            pantalla.setText(opcion1 + " " + operador + " " + opcion2);
        }
    }

    private String ejecutarOperacion(String numeroUno, String numeroDos, String op) {
        if (numeroUno.contains("Error") || numeroDos.contains("Error")) {
            return "Error";
        }
        
        double d1 = Double.parseDouble(numeroUno.trim());
        double d2 = Double.parseDouble(numeroDos.trim());
        double resultado = 0;

        switch (op) {
            case "+": resultado = d1 + d2; break;
            case "-": resultado = d1 - d2; break;
            case "X": resultado = d1 * d2; break;
            case "/":
                if (d2 == 0) {
                    return "Error al dividir entre 0";
                }
                resultado = d1 / d2;
                break;
            case "^":
                resultado = Math.pow(d1, d2);
                break;
        }

        return formatearResultado(resultado);
    }

    private String ejecutarRaiz(String numero) {
        if (numero.contains("Error")) return "Error";
        double n = Double.parseDouble(numero.trim());
        if (n < 0) {
            return "Error (Raiz Neg)";
        }
        return formatearResultado(Math.sqrt(n));
    }

    private String ejecutarPorcentaje(String numero) {
        if (numero.contains("Error")) return "Error";
        double n = Double.parseDouble(numero.trim());
        return formatearResultado(n / 100.0);
    }

    private String formatearResultado(double resultado) {
        if (resultado % 1 == 0) {
            return String.valueOf((long) resultado);
        } else {
            return String.valueOf(resultado);
        }
    }
}