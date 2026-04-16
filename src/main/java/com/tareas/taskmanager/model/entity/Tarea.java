package com.tareas.taskmanager.model.entity;

import lombok.Getter;

@Getter
public class Tarea {

    private static int contador;

    private int id;
    private int usuarioId;
    private String titulo;
    private String descripcion;

    private Estado estado;

    public Tarea(String titulo, String descripcion){
        this.id = ++contador;
        cambiarTitulo(titulo);
        cambiarDescripcion(descripcion);
        this.estado = Estado.PENDIENTE;
    }

    public void cambiarTitulo(String tit){
        if(tit == null || tit.isBlank()){
            throw new IllegalArgumentException("No se puede cambiar el titulo a uno vacio");
        } 
            this.titulo = tit;
    }

    public void cambiarDescripcion(String desc){
        this.descripcion = (desc ==null || desc.isBlank()) ? "" : desc;
     }

    public void asignarUsuarioPorId(int id){
        if(id<=0){
            throw new IllegalArgumentException("ID de usuario invalido");
        }
        this.usuarioId = id;
    }

    public void completarTarea() {
        this.estado = Estado.COMPLETADA;
    }
}
