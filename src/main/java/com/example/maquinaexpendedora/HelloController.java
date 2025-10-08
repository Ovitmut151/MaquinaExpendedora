package com.example.maquinaexpendedora;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import javax.swing.*;

public class HelloController {

    public Button btn1;
    public Button btn2;
    public Button btn3;
    public Button btn4;
    public Button btn5;
    public Button btn6;
    @FXML
    private TextField tfProducto;
    public void initialize(){

        // Boton1
        Image img1 = new Image(getClass().getResourceAsStream("/images/chocoboms.png"));
        ImageView iv1 = new ImageView(img1);
        btn1.setGraphic(iv1);
        btn1.setContentDisplay(ContentDisplay.TOP);
        iv1.setPreserveRatio(false);
        iv1.setFitHeight(120);
        iv1.setFitWidth(120);

        // Boton2
        Image img2 = new Image(getClass().getResourceAsStream("/images/botella_agua.png"));
        ImageView iv2 = new ImageView(img2);
        btn2.setGraphic(iv2);
        btn2.setContentDisplay(ContentDisplay.TOP);
        iv2.setPreserveRatio(false);
        iv2.setFitHeight(120);
        iv2.setFitWidth(120);

        // Boton3
        Image img3 = new Image(getClass().getResourceAsStream("/images/monster.png"));
        ImageView iv3 = new ImageView(img3);
        btn3.setGraphic(iv3);
        btn3.setContentDisplay(ContentDisplay.TOP);
        iv3.setPreserveRatio(false);
        iv3.setFitHeight(120);
        iv3.setFitWidth(120);

        // Boton4
        Image img4 = new Image(getClass().getResourceAsStream("/images/aquarius.png"));
        ImageView iv4 = new ImageView(img4);
        btn4.setGraphic(iv4);
        btn4.setContentDisplay(ContentDisplay.TOP);
        iv4.setPreserveRatio(false);
        iv4.setFitHeight(120);
        iv4.setFitWidth(120);

        // Boton5
        Image img5 = new Image(getClass().getResourceAsStream("/images/kitkat.png"));
        ImageView iv5 = new ImageView(img5);
        btn5.setGraphic(iv5);
        btn5.setContentDisplay(ContentDisplay.TOP);
        iv5.setPreserveRatio(false);
        iv5.setFitHeight(120);
        iv5.setFitWidth(120);

        // Boton6
        Image img6 = new Image(getClass().getResourceAsStream("/images/peluquin.png"));
        ImageView iv6 = new ImageView(img6);
        btn6.setGraphic(iv6);
        btn6.setContentDisplay(ContentDisplay.TOP);
        iv6.setPreserveRatio(false);
        iv6.setFitHeight(120);
        iv6.setFitWidth(120);

        // Uso botones

        btn1.setOnAction(e->tfProducto.setText("Chocoboms -> 2,30€"));
        btn2.setOnAction(e->tfProducto.setText("Agua -> 1€"));
        btn3.setOnAction(e->tfProducto.setText("Monster -> 2,10€"));
        btn4.setOnAction(e->tfProducto.setText("Aquarius -> 2,30€"));
        btn5.setOnAction(e->tfProducto.setText("Kit Kat -> 2,70€"));
        btn6.setOnAction(e->tfProducto.setText("Peluquin -> 7€"));

}
}
