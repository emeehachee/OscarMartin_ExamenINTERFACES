/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.oscarmartin_exament2.modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 *
 * @author Alumno
 */
public class GestionPacientes {
    
    List<Paciente> pacientes;

    public GestionPacientes() {
        this.pacientes = new ArrayList<>();
        
        pacientes.add(new Paciente("URG-01", "Laura Gomez Ruiz", Servicio.URGENCIAS, 3, false, "Ingresado"));
        pacientes.add(new Paciente("UCI-04", "Carlos Mendoze Gil", Servicio.UCI, 5, true, "Ingresado"));
        pacientes.add(new Paciente("MED-12", "Elena Navarro Sanz", Servicio.MEDICINA_INTERNA, 2, false, "Ingresado"));
        pacientes.add(new Paciente("TRA-08", "Javier Ortiz Cano", Servicio.TRAUMATOLOGIA, 1, false, "Alta Medica"));
    }
    
    public void insertarPaciente(Paciente p){
        pacientes.add(p);
    }
    
    public void borrarPaciente(String id){
        for(int i=0; i<pacientes.size();i++){
            if(pacientes.get(i).getIdCama().equals(id)){
                pacientes.remove(i);
            }
        }
    }
    
    public void marcarAlta(String id){
        Paciente p=null;
        for(int i=0; i<pacientes.size();i++){
            if(pacientes.get(i).getIdCama().equals(id)){
                p=pacientes.get(i);
            }
        }
        
        p.setEstado("Alta Medica");
    }
    
    public List<Paciente> getIngresados(){
        List<Paciente> ingresados= new ArrayList<>();
        
        for(int i=0; i<pacientes.size();i++){
            if(pacientes.get(i).getEstado().equals("Ingresado")){
                ingresados.add(pacientes.get(i));
            }
        }
        
        return ingresados;
    }
    
    public List<Paciente> getListaFiltrada(Servicio servicio){
        List<Paciente> listaFiltrada= new ArrayList<>();
        
        for(int i=0; i<pacientes.size();i++){
            if(pacientes.get(i).getServicio() == servicio){
                listaFiltrada.add(pacientes.get(i));
            }
        }
        
        return listaFiltrada;
        
    }
    
    public boolean validarCama(String idCama){
        boolean repetido=false;
        for(int i=0; i<pacientes.size();i++){
            if(pacientes.get(i).getIdCama().equals(idCama)){
                repetido=true;
            }
        }
        
        return repetido;
    }
    
    public boolean altaYaTramitada(String idCama){
        boolean tramitada=false;
        for(int i=0; i<pacientes.size();i++){
            if(pacientes.get(i).getIdCama().equals(idCama)){
                if(pacientes.get(i).getEstado().equals("Alta Medica"))
                tramitada=true;
            }
        }
        
        return tramitada;
    }
    
    public List<Paciente> getLista(){
        return Collections.unmodifiableList(pacientes);      
    }  
    
}
