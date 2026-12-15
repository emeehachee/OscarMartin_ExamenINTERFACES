/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.oscarmartin_exament2.controller;

import com.mycompany.oscarmartin_exament2.modelo.GestionPacientes;
import com.mycompany.oscarmartin_exament2.modelo.Paciente;
import com.mycompany.oscarmartin_exament2.modelo.Servicio;
import com.mycompany.oscarmartin_exament2.view.formularioRegistro;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 *
 * @author Alumno
 */
public class formularioRegistroController {
    
    formularioRegistro vista;
    GestionPacientes modelo;
    Paciente pacienteNuevo;

    public formularioRegistroController(formularioRegistro vista, GestionPacientes modelo) {
        this.vista = vista;
        this.modelo=modelo;
        
        this.vista.addConfirmar(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               confirmar();
            }
        });
        
        this.vista.addCancelar(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               cancelar();
            }
        });
    }
    
    public void confirmar(){
        
        String idCama= this.vista.getCama();
        String nombreApellidos= this.vista.getNombreApellidos();
        
        if(idCama.trim().isEmpty() || nombreApellidos.trim().isEmpty()){
            this.vista.mostrarAviso("La cama y/o el nombre no pueden estar vacios!");
        }else{
            boolean repetido=modelo.validarCama(idCama);
            
            if(repetido){
                this.vista.mostrarAviso("El id de cama esta repeitido!, introduce otro distinto...");
            }else{
                String s = this.vista.getServicio();
        
                Servicio servicio=null;
                if(s.equals("Medicina Interna")){
                   servicio = Servicio.MEDICINA_INTERNA;
                }else{
                   servicio = Servicio.valueOf(s.toUpperCase());  
                }

                int gravedad = this.vista.getGravedad();
                boolean aislamiento = this.vista.getAislamiento();

                pacienteNuevo= new Paciente(idCama,nombreApellidos,servicio,gravedad,aislamiento, "Ingresado");

                vista.cerrarVentana();
                
            }
            
        }
    }
    
    public void cancelar(){
        this.vista.cerrarVentana();
    }
    
    public Paciente getPacienteNuevo(){
        return pacienteNuevo;
    }
    
    
    
}
