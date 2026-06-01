package br.edu.ufersa.javafxteste.jv;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Label;

public class PrimerAapl
    extends Application {
        @Override
        public void start(Stage primaryStage) throws Exception {
            Label mensagem = new Label();
            mensagem.setText("Lavinia Santana");
            Scene cena = new Scene(mensagem, 250, 100);
            primaryStage.setTitle("Aprendendo JavaFX");
            primaryStage.setScene(cena);
            primaryStage.show();
        }

        public static void main(String args[]){
            launch();
        }
    }

