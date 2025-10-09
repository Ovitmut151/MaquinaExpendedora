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
    private int cantidadProductos= 0;

    // Precios de los productos
    private final double precio1 = 2.30;
    private final double precio2 = 1.00;
    private final double precio3 = 2.10;
    private final double precio4 = 2.30;
    private final double precio5 = 2.70;
    private final double precio6 = 7.00;

    // Cantidad de los productos
    private int cantidad1= 1;
    private int cantidad2= 5;
    private int cantidad3= 10;
    private int cantidad4= 20;
    private int cantidad5= 13;
    private int cantidad6= 2;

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

        // Uso botones productos con set on
        btn1.setOnAction(e -> seleccionarProducto("Chocoboms", precio1 , cantidad1));
        btn2.setOnAction(e -> seleccionarProducto("Agua", precio2, cantidad2));
        btn3.setOnAction(e -> seleccionarProducto("Monster", precio3,  cantidad3));
        btn4.setOnAction(e -> seleccionarProducto("Aquarius", precio4, cantidad4));
        btn5.setOnAction(e -> seleccionarProducto("Kit Kat", precio5,  cantidad5));
        btn6.setOnAction(e -> seleccionarProducto("Peluquin", precio6,  cantidad6));

        btn7.setOnAction(this::EventoConFiltro);
        btn8.setOnAction(this::EventoConFiltro);
        btn9.setOnAction(this::EventoConFiltro);
        btn10.setOnAction(this::EventoConFiltro);
        btn11.setOnAction(this::EventoConFiltro);

        // El boton cancelar
        btn12.setOnAction(e ->{

            if (creditoActual > 0) {

                tfResultado.setText("");
                tfProducto.setText("Seleccione un producto");
                tfResto.setText(String.format("Resto: %.2f€", creditoActual));
                tfResultado.setText("OPERACIÓN CANCELADA");
                creditoActual = 0;
                actualizarCredito();

                Timer timer = new Timer(3000, (ActionEvent a) -> {
                    tfResto.setText("");
                    tfResultado.setText("");
                    ((Timer) a.getSource()).stop();
                });

                //Hace que solo se ejecute una vez
                timer.setRepeats(false);
                timer.start();
            } else if (productoSeleccionado.isEmpty()){

                tfResultado.setText("");

            }else {
                tfProducto.setText("Seleccione un producto");
                tfResultado.setText("OPERACIÓN CANCELADA");

                Timer timer = new Timer(3000, (ActionEvent a) -> {
                    tfResultado.setText("");
                    ((Timer) a.getSource()).stop();
                });

                timer.setRepeats(false);
                timer.start();
            }
        });
        btn13.setOnAction(e ->{
            comprar();
        });

    }

    // Seleccionar producto
    private void seleccionarProducto(String nombre, double precio, int cantidad) {
        productoSeleccionado = nombre;
        precioSeleccionado = precio;
        cantidadProductos= cantidad;

        tfCredito.setText(String.format("Crédito: %.2f€", creditoActual));
        tfProducto.setText(nombre + " -> " + precio + "€");
        tfResultado.setText("");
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

        if (cantidadProductos <= 0) {
            tfResultado.setText("AGOTADO");

            // Temporizador para limpiar el mensaje
            Timer timer = new Timer(3000, (ActionEvent a) -> {
                tfResultado.setText("");
                tfProducto.setText("Seleccione un producto");
                tfResultado.setText("");
                ((Timer) a.getSource()).stop();
            });
            timer.setRepeats(false);
            timer.start();
            return;
        }

        if (creditoActual < precioSeleccionado) {
            tfResultado.setText("SALDO INSUFICIENTE");

            Timer timer = new Timer(3000, (ActionEvent a) -> {
                tfResultado.setText("");
                tfProducto.setText("Seleccione un producto");
                ((Timer) a.getSource()).stop();
            });

            timer.setRepeats(false);
            timer.start();
            return;

        } else {

            if (productoSeleccionado.equals("Chocoboms")) {
                cantidad1--;
            } else if (productoSeleccionado.equals("Agua")) {
                cantidad2--;
            } else if (productoSeleccionado.equals("Monster")) {
                cantidad3--;
            } else if (productoSeleccionado.equals("Aquarius")) {
                cantidad4--;
            } else if (productoSeleccionado.equals("Kit Kat")) {
                cantidad5--;
            } else if (productoSeleccionado.equals("Peluquin")) {
                cantidad6--;
            }

            if (productoSeleccionado.equals("Chocoboms")) cantidadProductos = cantidad1;
            if (productoSeleccionado.equals("Agua")) cantidadProductos = cantidad2;
            if (productoSeleccionado.equals("Monster")) cantidadProductos = cantidad3;
            if (productoSeleccionado.equals("Aquarius")) cantidadProductos = cantidad4;
            if (productoSeleccionado.equals("Kit Kat")) cantidadProductos = cantidad5;
            if (productoSeleccionado.equals("Peluquin")) cantidadProductos = cantidad6;

            double resto = creditoActual - precioSeleccionado;

            tfResultado.setText("¡No olvide recoger su " + productoSeleccionado + "!");

            // Limpiar y resetear estados
            productoSeleccionado = "";
            tfProducto.clear();
            creditoActual = 0.0;
            actualizarCredito();

            tfResto.setText(String.format("Resto: %.2f€", resto));

            Timer timer = new Timer(3000, (ActionEvent a) -> {
                tfResultado.setText("");
                tfResto.setText("");
                tfProducto.setText("Seleccione un producto");
                ((Timer) a.getSource()).stop();
            });

            timer.setRepeats(false);
            timer.start();
        }
    }

    // Botones con evento de filtro
    private void EventoConFiltro(javafx.event.ActionEvent event) {

        Button clickedButton = (Button) event.getSource();
        String buttonId = clickedButton.getId();

        double precio = 0.0;

        switch (buttonId) {
            case "btn7":
                precio = 0.10;
                break;
            case "btn8":
                precio = 0.20;
                break;
            case "btn9":
                precio = 0.50;
                break;
            case "btn10":
                precio = 1.00;
                break;
            case "btn11":
                precio = 2.00;
                break;
            default:
                return;
        }

        agregarCredito(precio);
    }
}