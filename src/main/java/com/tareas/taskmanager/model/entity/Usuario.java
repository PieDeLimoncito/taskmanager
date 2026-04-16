package com.tareas.taskmanager.model.entity;

import lombok.Getter;

@Getter
public class Usuario{

    private static int contador;
    private int id;
    private String nombre;
    private int edad;
    private String profesion;

    public Usuario(String nombre, int edad, String profesion){
        this.id = ++contador;
        cambiarNombre(nombre);
        cambiarEdad(edad);
        cambiarProfesion(profesion);
    }

    public void cambiarNombre(String nmb){
        if(nmb == null || nmb.isBlank()){
            throw new IllegalArgumentException("No se puede cambiar el nombre a uno vacio");
        } 
            this.nombre = nmb;
    }

    public void cambiarEdad(int ed){
        if(ed <= 0 || ed >150){
            throw new IllegalArgumentException("Edad no valida para cambio");
        } 
            this.edad = ed;
    }

    public void cambiarProfesion(String profe){
        if(profe==null || profe.isBlank()){
            throw new IllegalArgumentException("Profesion debe ser especificada");
        } 
            this.profesion = profe;
    }
}