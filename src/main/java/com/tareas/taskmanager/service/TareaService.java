package com.tareas.taskmanager.service;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.tareas.taskmanager.model.dto.CrearTareaDTO;
import com.tareas.taskmanager.model.dto.TareaDTO;
import com.tareas.taskmanager.model.entity.Tarea;
import com.tareas.taskmanager.mapper.TareaMapper;

@Service
public class TareaService {

    private List<Tarea> tareas;
    private final UsuarioService servicioDeUsuario;

    public TareaService(UsuarioService servicioDeUsuario) {
        this.tareas = new ArrayList<>();
        this.servicioDeUsuario = servicioDeUsuario;
    }

    public TareaDTO crearTarea(CrearTareaDTO ctd){
        if(ctd == null){
            throw new IllegalArgumentException("Solicitud vacia");
        }

        if(ctd.getTitulo().isBlank()){
            throw new IllegalArgumentException("No se puede crear una tarea sin titulo");
        }

        var t = TareaMapper.toEntity(ctd);

        tareas.add(t);
        return TareaMapper.toDto(t);
    }

    public List<TareaDTO> listarTareas(){
        return tareas.stream()
        .map(TareaMapper::toDto)
        .toList();
    }

    public TareaDTO marcarTareaComoCompletadaPorId(int id){
        var tarea = buscarTareaEntityPorId(id);
        tarea.completarTarea();
        return TareaMapper.toDto(tarea);
    }

    public TareaDTO asignarTareaAUnUsuario(int usuarioId, int tareaId){

        servicioDeUsuario.buscarUsuarioPorId(usuarioId);

        var tarea =  buscarTareaEntityPorId(tareaId);

        tarea.asignarUsuarioPorId(usuarioId);

        return TareaMapper.toDto(tarea);
    }

    private Tarea buscarTareaEntityPorId(int id){
        for (Tarea t : tareas) {
            if(t.getId()== id){
                return t;
            }
        }
        throw new IllegalArgumentException("Tarea no encontrada con el ID suministrado");
    }
    

    public TareaDTO buscarTareaPorId(int id){
        var t = buscarTareaEntityPorId(id);
        return TareaMapper.toDto(t);

    }

    public List<TareaDTO> listarTareasPorUsuario(int usuarioId){
        return tareas.stream()
        .filter(t -> t.getUsuarioId()==usuarioId)
        .map(TareaMapper::toDto)
        .toList();
    }

}
