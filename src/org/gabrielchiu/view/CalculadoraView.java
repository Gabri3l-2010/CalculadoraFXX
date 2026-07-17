package org.gabrielchiu.view;

import org.gabrielchiu.controller.CalculadoraController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class CalculadoraView {
 
    private VBox view;
    private Label pantalla;
    private GridPane cuadroBotones;
    private CalculadoraController controlador;

    public CalculadoraView(CalculadoraController controlador) {
        this.controlador = controlador;
 
        view = new VBox(15);
        view.setPadding(new Insets(15));
        view.setAlignment(Pos.CENTER);
        view.setStyle("-fx-background-color: #1E222B;");
 
        pantalla = new Label("0");
        pantalla.setFont(Font.font("Consolas", FontWeight.BOLD, 40));
        pantalla.setMaxWidth(Double.MAX_VALUE);
        pantalla.setAlignment(Pos.CENTER_RIGHT); 
        pantalla.setStyle("-fx-background-color: #282C34; -fx-text-fill: #FFFFFF; -fx-padding: 10 15 10 10; -fx-background-radius: 5px;");
 
        cuadroBotones = new GridPane();
        cuadroBotones.setHgap(12);
        cuadroBotones.setVgap(12);
        cuadroBotones.setAlignment(Pos.CENTER);
 
        Button btnClear = nuevoBoton("C");
        Button btnRaiz = nuevoBoton("√");
        Button btnPotencia = nuevoBoton("^");
        Button btnDivision = nuevoBoton("/");
        Button btnSiete = nuevoBoton("7");
        Button btnOcho = nuevoBoton("8");
        Button btnNueve = nuevoBoton("9");
        Button btnMultiplicar = nuevoBoton("X");
        Button btnCuatro = nuevoBoton("4");
        Button btnCinco = nuevoBoton("5");
        Button btnSeis = nuevoBoton("6");
        Button btnMenos = nuevoBoton("-");
        Button btnUno = nuevoBoton("1");
        Button btnDos = nuevoBoton("2");
        Button btnTres = nuevoBoton("3");
        Button btnMas = nuevoBoton("+");
        Button btnPorcentaje = nuevoBoton("%");
        Button btnCero = nuevoBoton("0");
        Button btnPunto = nuevoBoton(".");
        Button btnIgual = nuevoBoton("=");
 
        cuadroBotones.add(btnClear, 0, 0);
        cuadroBotones.add(btnRaiz, 1, 0);
        cuadroBotones.add(btnPotencia, 2, 0);
        cuadroBotones.add(btnDivision, 3, 0);
        cuadroBotones.add(btnSiete, 0, 1);
        cuadroBotones.add(btnOcho, 1, 1);
        cuadroBotones.add(btnNueve, 2, 1);
        cuadroBotones.add(btnMultiplicar, 3, 1);
        cuadroBotones.add(btnCuatro, 0, 2);
        cuadroBotones.add(btnCinco, 1, 2);
        cuadroBotones.add(btnSeis, 2, 2);
        cuadroBotones.add(btnMenos, 3, 2);
        cuadroBotones.add(btnUno, 0, 3);
        cuadroBotones.add(btnDos, 1, 3);
        cuadroBotones.add(btnTres, 2, 3);
        cuadroBotones.add(btnMas, 3, 3);
        cuadroBotones.add(btnPorcentaje, 0, 4);
        cuadroBotones.add(btnCero, 1, 4);
        cuadroBotones.add(btnPunto, 2, 4);
        cuadroBotones.add(btnIgual, 3, 4);
 
        view.getChildren().addAll(pantalla, cuadroBotones);
    }
 
    public VBox getView() {
        return view;
    }
 
    private Button nuevoBoton(String texto) {
        Button btn = new Button(texto);
        btn.setPrefSize(50, 50);
        btn.setFont(Font.font("Consolas", FontWeight.NORMAL, 20));
        
        if (texto.matches("[X\\-+=/√^%]")) {
            String colorAzul = "-fx-background-color: #4B6E9C; -fx-text-fill: #FFFFFF; -fx-background-radius: 5px; -fx-cursor: hand;";
            String colorAzulPresionado = "-fx-background-color: #355075; -fx-text-fill: #FFFFFF; -fx-background-radius: 5px;";
            btn.setStyle(colorAzul);
            btn.setOnMousePressed(e -> {
                btn.setStyle(colorAzulPresionado);
                btn.setTranslateY(2);
            });
            btn.setOnMouseReleased(e -> {
                btn.setStyle(colorAzul);
                btn.setTranslateY(0);
            });
            
        } else if (texto.equals("C")) {
            String colorMenta = "-fx-background-color: #4ECDC4; -fx-text-fill: #1E222B; -fx-font-weight: bold; -fx-background-radius: 5px; -fx-cursor: hand;";
            String colorMentaPresionado = "-fx-background-color: #3DB3AB; -fx-text-fill: #1E222B; -fx-font-weight: bold; -fx-background-radius: 5px;";
            btn.setStyle(colorMenta);
            btn.setOnMousePressed(e -> {
                btn.setStyle(colorMentaPresionado);
                btn.setTranslateY(2);
            });
            btn.setOnMouseReleased(e -> {
                btn.setStyle(colorMenta);
                btn.setTranslateY(0);
            });
            
        } else {
            String colorNormal = "-fx-background-color: #3E4451; -fx-text-fill: #FFFFFF; -fx-background-radius: 5px; -fx-cursor: hand;";
            String colorPresionado = "-fx-background-color: #2C313C; -fx-text-fill: #FFFFFF; -fx-background-radius: 5px;";
            
            btn.setStyle(colorNormal);
            btn.setOnMousePressed(e -> {
                btn.setStyle(colorPresionado);
                btn.setTranslateY(2);
            });
            btn.setOnMouseReleased(e -> {
                btn.setStyle(colorNormal);
                btn.setTranslateY(0);
            });
        }
 
        btn.setOnAction(e -> controlador.procesoDeEntrada(texto, pantalla));
        return btn;
    }
}