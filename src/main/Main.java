package main;

import javax.swing.*;
import java.awt.Color;

public class Main {

    public static void main(String[] args) {
       Interfaz principal = new Interfaz();
       
       principal.setTitle("Menu de java"); // Titulo de la Ventana
       principal.setBounds(100,100,400,500); // Tamaño de la ventada (X, Y, ancho, largo)
       principal.setLocationRelativeTo(null); // Posicion de la venta
       principal.getContentPane().setBackground(Color.cyan);
       principal.setVisible(true); //Mostrar la vetana
       principal.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Cerrar la ventana del programa
    }
    
}
