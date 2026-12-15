/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.oscarmartin_exament2.modelo;

/**
 *
 * @author Alumno
 */
public class Paciente {
    
    String idCama;
    String nombrePaciente;
    Servicio servicio;
    int gravedad;
    boolean ailamiento;
    String estado;

    public Paciente(String idCama, String nombrePaciente, Servicio servicio, int gravedad, boolean ailamiento, String estado) {
        this.idCama = idCama;
        this.nombrePaciente = nombrePaciente;
        this.servicio = servicio;
        this.gravedad = gravedad;
        this.ailamiento = ailamiento;
        this.estado = estado;
    }

    public String getIdCama() {
        return idCama;
    }

    public void setIdCama(String idCama) {
        this.idCama = idCama;
    }

    public String getNombrePaciente() {
        return nombrePaciente;
    }

    public void setNombrePaciente(String nombrePaciente) {
        this.nombrePaciente = nombrePaciente;
    }

    public Servicio getServicio() {
        return servicio;
    }

    public void setServicio(Servicio servicio) {
        this.servicio = servicio;
    }

    public int getGravedad() {
        return gravedad;
    }

    public void setGravedad(int gravedad) {
        this.gravedad = gravedad;
    }

    public boolean isAilamiento() {
        return ailamiento;
    }

    public void setAilamiento(boolean ailamiento) {
        this.ailamiento = ailamiento;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String[] arrayToString() {
        String[] datos = new String[6];
        datos[0]=idCama;
        datos[1]=nombrePaciente;
        
        if(servicio==Servicio.URGENCIAS){
            datos[2]="Urgencias";
        }else if(servicio==Servicio.MEDICINA_INTERNA){
            datos[2]="Medicina Interna";
        }else if(servicio==Servicio.UCI){
            datos[2]="UCI";
        }else if(servicio==Servicio.TRAUMATOLOGIA){
            datos[2]="Traumatologia";
        }
        datos[3]=String.valueOf(gravedad);
        if(ailamiento){
            datos[4]="Si";
        }else{
            datos[4]="No";
        }
        datos[5]=estado;
        return datos;
    }
    
    
    
    
}
