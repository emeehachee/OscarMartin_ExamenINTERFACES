/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.oscarmartin_exament2.controller;

import com.mycompany.oscarmartin_exament2.modelo.GestionPacientes;
import com.mycompany.oscarmartin_exament2.modelo.Paciente;
import com.mycompany.oscarmartin_exament2.modelo.Servicio;
import com.mycompany.oscarmartin_exament2.view.formularioRegistro;
import com.mycompany.oscarmartin_exament2.view.ventanaPrincipal;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 *
 * @author Alumno
 */
public class ventanaPrincipalController {
    
    ventanaPrincipal vista;
    GestionPacientes modelo;

    public ventanaPrincipalController(ventanaPrincipal vista, GestionPacientes modelo) {
        this.vista = vista;
        this.modelo = modelo;
        
        this.vista.refrescarTabla(modelo.getLista());
        actualizarNumeros();
        
        this.vista.addFiltro(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                filtrar();
                
            }
        });
        
        this.vista.addNuevo(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                nuevo();
            }
        });
        
        this.vista.addTramitarAlta(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tramitarAlta();
            }
        });
        
        this.vista.addEliminar(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                elimiar();
            }
        });
    }
    
    public void filtrar(){
        String filtra= this.vista.getFiltroSeleccionado();
        
        if(!filtra.equals("Todos")){
            Servicio servicio=null;
            
            if(filtra.equals("Medicina Interna")){
               servicio = Servicio.MEDICINA_INTERNA;
               
            }else{
               servicio = Servicio.valueOf(filtra.toUpperCase());  
            }
        
            this.vista.refrescarTabla(modelo.getListaFiltrada(servicio));   
        }else{
         this.vista.refrescarTabla(modelo.getLista());   
        }
        
        actualizarNumeros();
        
    }
    
    public void nuevo(){
        Paciente p = abrirFormulario();
        
        if(p!=null){
            modelo.insertarPaciente(p);
            
            this.vista.refrescarTabla(modelo.getLista());
            actualizarNumeros();
            this.vista.setOpcionFiltroTodos();
        } 
    }
    
    public void tramitarAlta(){
        int fila = this.vista.getFilaSelecionada();
        
        if(fila==-1){
           this.vista.mostrarAviso("Ninguna fila seleccionada");
        }else{
            String id = vista.getIDCama(fila);
            if(modelo.altaYaTramitada(id)){
                this.vista.mostrarAviso("El paciente ya tiene la alta medica!");
            }else{
                modelo.marcarAlta(id);
                this.vista.refrescarTabla(modelo.getLista()); 
                actualizarNumeros();
            }
        }
    }
    
    public void elimiar(){
        
        int fila = this.vista.getFilaSelecionada();
        
        if(fila==-1){
           this.vista.mostrarAviso("Ninguna fila seleccionada");
        }else{
            boolean cambio= this.vista.confirmarCambio("Deseas eliminar al paciente?");
            if(cambio){
                String id = vista.getIDCama(fila);
                modelo.borrarPaciente(id);
                this.vista.refrescarTabla(modelo.getLista());
                actualizarNumeros();   
            }
        }
        
    }
    
    public int totalRegistros(){      
        return modelo.getLista().size();       
    }
    
    public int totalPacientes(){
        return modelo.getIngresados().size();
    }
    
    public void actualizarNumeros(){
        this.vista.setTotalRegistros(totalRegistros());
        this.vista.setTotalPacientes(totalPacientes());
    }
    
    public Paciente abrirFormulario(){
        
        formularioRegistro vistaFormulario = new formularioRegistro(vista, true);
        
        formularioRegistroController controllerFormulario =new formularioRegistroController(vistaFormulario, modelo);
        
        vistaFormulario.setVisible(true);
        
        return controllerFormulario.getPacienteNuevo();
        
    }
    
    
    
    
}
