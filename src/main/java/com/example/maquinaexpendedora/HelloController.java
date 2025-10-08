package com.example.maquinaexpendedora;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.logging.Handler;

public class HelloController {

    public Button btn1;
    public Button btn2;
    public Button btn3;
    public Button btn4;
    public Button btn5;
    public Button btn6;
    public Button btn7;
    public Button btn8;
    public Button btn9;
    public Button btn10;
    public Button btn11;
    public Button btn12;
    public Button btn13;
    @FXML
    private TextField tfProducto;
    @FXML
    private TextField tfCredito;
    @FXML
    private TextField tfResultado;
    @FXML
    private TextField tfResto;

    private double creditoActual = 0.0;
    private double precioSeleccionado = 0.0;
    private String productoSeleccionado = "";

    // Precios de los productos
    private final double precio1 = 2.30;
    private final double precio2 = 1.00;
    private final double precio3 = 2.10;
    private final double precio4 = 2.30;
    private final double precio5 = 2.70;
    private final double precio6 = 7.00;

    public void initialize() {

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

        tfCredito.setText(String.format("Crédito: %.2f€", creditoActual));
        tfProducto.setText("Seleccione un producto");

        // Uso botones productos

        btn1.setOnAction(e -> seleccionarProducto("Chocoboms", precio1));
        btn2.setOnAction(e -> seleccionarProducto("Agua", precio2));
        btn3.setOnAction(e -> seleccionarProducto("Monster", precio3));
        btn4.setOnAction(e -> seleccionarProducto("Aquarius", precio4));
        btn5.setOnAction(e -> seleccionarProducto("Kit Kat", precio5));
        btn6.setOnAction(e -> seleccionarProducto("Peluquin", precio6));

        // Uso botones credito

        btn7.setOnAction(e -> agregarCredito(0.10));
        btn8.setOnAction(e -> agregarCredito(0.20));
        btn9.setOnAction(e -> agregarCredito(0.50));
        btn10.setOnAction(e -> agregarCredito(1));
        btn11.setOnAction(e -> agregarCredito(2));

        // El boton cancelar vuelve ttodo a su estado original y si te queda resto te lo da y desaparece a los 3 segundos
        btn12.setOnAction(e ->{

            if (creditoActual > 0) {

                tfResultado.setText("");
                tfProducto.setText("Seleccione un producto");
                tfResto.setText(String.format("Resto: %.2f€", creditoActual));

                creditoActual = 0;
                actualizarCredito();

                Timer timer = new Timer(3000, (ActionEvent a) -> {
                    tfResto.setText("");
                    ((Timer) a.getSource()).stop();
                });

                //Hace que solo se ejecute una vez
                timer.setRepeats(false);
                timer.start();
            } else {
                tfProducto.setText("Seleccione un producto");
            }
        });
        btn13.setOnAction(e ->{
            comprar();
        });

    }

    // Seleccionar producto
    private void seleccionarProducto(String nombre, double precio) {
        productoSeleccionado = nombre;
        precioSeleccionado = precio;
        tfCredito.setText(String.format("Crédito: %.2f€", creditoActual));
        tfProducto.setText(nombre + " -> " + precio + "€");
        tfResultado.setText(""); // Limpia mensajes previos
        tfResto.setText("");
    }

    // Metodo agregar credito
    private void agregarCredito (double cantidad){
        creditoActual=creditoActual+cantidad;
        actualizarCredito();
    }

    // Metodo actualizar credito
    private void actualizarCredito(){
        tfCredito.setText(String.format("Crédito: %.2f€", creditoActual));
    }

    // Metodo comprar producto

    private void comprar() {
        if (productoSeleccionado.isEmpty()) {
            tfResultado.setText("Seleccione un producto primero");
            return;
        }

        if (creditoActual < precioSeleccionado) {
            tfResultado.setText("SALDO INSUFICIENTE");

            Timer timer = new Timer(3000, (ActionEvent a) -> {
                tfResultado.setText("");
                tfProducto.setText("Seleccione un producto");
                ((Timer) a.getSource()).stop();
            });

            //Hace que solo se ejecute una vez
            timer.setRepeats(false);
            timer.start();

        } else if (creditoActual > 0.01) {
            creditoActual -= precioSeleccionado;
            actualizarCredito();

            tfResultado.setText("¡No olvide recogerlo!");
            productoSeleccionado = "";
            tfProducto.clear();
            tfCredito.clear();
            tfResto.setText(String.format("Resto: %.2f€", creditoActual));

            Timer timer = new Timer(3000, (ActionEvent a) -> {
                tfResultado.setText("");
                productoSeleccionado = "";
                tfResto.setText("");
                ((Timer) a.getSource()).stop();
            });

            //Hace que solo se ejecute una vez
            timer.setRepeats(false);
            timer.start();

            creditoActual=0;
            actualizarCredito();
        } else {
            creditoActual -= precioSeleccionado;
            actualizarCredito();
            tfResultado.setText("Gracias por su compra de " + productoSeleccionado + "!");
            productoSeleccionado = "";
            tfProducto.clear();
            tfResto.setText("Sin Resto");
        }
    }

}
