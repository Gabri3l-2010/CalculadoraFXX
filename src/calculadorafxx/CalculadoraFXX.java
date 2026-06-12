package org.gabrielchiu.system;
 
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
 
public class main extends Application {
 
    @Override
    public void start(Stage escenarioPrincipal) throws Exception {
 
        VBox raiz = new VBox(10);
 
        Scene escena = new Scene(raiz, 400, 300);
 
        raiz.setAlignment(Pos.CENTER);
 
        escenarioPrincipal.setTitle("Calculadora Gabriel Chiu");
        escenarioPrincipal.setScene(escena);
        escenarioPrincipal.show();
    }
 
    public static void main(String[] args) {
        launch(args);
    }
}