package main;

import java.awt.event.*;
import javax.swing.*;

class Interfaz extends JFrame implements ActionListener{
    private JLabel nombre, nombre2, apellido, apellido2;
    private JTextField cajaTexto, cajaTexto2,cajaTexto3,cajaTexto4;
    private JButton botonEnvio; 
    
    public Interfaz(){
        this.setLayout(null);
        
        nombre = new JLabel("Ingrese tu primer nombre ");
        nombre.setBounds(45,30,150,150);
        this.add(nombre);        
        
        cajaTexto = new JTextField();
        cajaTexto.setBounds(45,70,250,30);
        this.add(cajaTexto);
        
        
        
        nombre2 = new JLabel("Ingrese tu segundo nombre ");
        nombre2.setBounds(45,110,150,100);
        this.add(nombre2);
        
        cajaTexto2 = new JTextField();
        cajaTexto2.setBounds(45,150,250,30);
        this.add(cajaTexto2);
        
        
        
        apellido = new JLabel("Ingrese tu primer apellido ");
        apellido.setBounds(45,190,150,100);
        this.add(apellido);
        
        cajaTexto3 = new JTextField();
        cajaTexto3.setBounds(45,230,250,30);
        this.add(cajaTexto3);
        
        
        
        apellido2 = new JLabel("Ingrese tu segundo apellido ");
        apellido2.setBounds(45,270,150,100);
        this.add(apellido2);
        
        cajaTexto4 = new JTextField();
        cajaTexto4.setBounds(45,310,250,30);
        this.add(cajaTexto4);
        
        
        botonEnvio = new JButton("Enviar");
        botonEnvio.setBounds(160,350,100,35);
        this.add(botonEnvio);
        botonEnvio.addActionListener(this);
        
        
        
    }
     public void actionPerformed(ActionEvent e){
        if (e.getSource() == botonEnvio){
            // Obtener texto Escrito
            String nombre = cajaTexto.getText() + " " +cajaTexto2.getText()+" "+cajaTexto3.getText() + " " +cajaTexto4.getText();
            
            //Mostrar Mensaje
            JOptionPane.showMessageDialog(null, nombre + " "+ nombre2+ " "+ apellido+ " "+ apellido2,
                    "Nombre Completo", JOptionPane.INFORMATION_MESSAGE);
        }
     }
}
