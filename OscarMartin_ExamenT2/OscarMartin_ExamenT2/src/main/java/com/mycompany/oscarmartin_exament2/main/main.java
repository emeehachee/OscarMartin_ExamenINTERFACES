/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.oscarmartin_exament2.main;

import com.formdev.flatlaf.FlatDarkLaf;
import com.mycompany.oscarmartin_exament2.controller.ventanaPrincipalController;
import com.mycompany.oscarmartin_exament2.modelo.GestionPacientes;
import com.mycompany.oscarmartin_exament2.view.ventanaPrincipal;
import javax.swing.SwingUtilities;

/**
 *
 * @author Alumno
 */
public class main {
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                
                FlatDarkLaf.setup();
                
                ventanaPrincipal vista = new ventanaPrincipal();
                GestionPacientes modelo = new GestionPacientes();
                
                new ventanaPrincipalController(vista,modelo);
                
                vista.setVisible(true);  
            }
        });
    }
    
}
