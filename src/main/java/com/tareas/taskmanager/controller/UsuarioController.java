package com.tareas.taskmanager.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tareas.taskmanager.model.dto.CrearUsuarioDTO;
import com.tareas.taskmanager.model.dto.UsuarioDTO;
import com.tareas.taskmanager.service.UsuarioService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;




@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public UsuarioDTO obtenerUsuarioPorId(@PathVariable int id) {
        return service.buscarUsuarioPorId(id);
    }
    
    @GetMapping
    public List<UsuarioDTO> listarUsuarios(){
        return service.listarUsuarios();
    }

    @PostMapping
    public UsuarioDTO crearUsuario(@RequestBody CrearUsuarioDTO dto) {
        return service.crearUsuario(dto);
    }

    @PutMapping("/{id}")
    public UsuarioDTO actualizUsuario(@PathVariable int id, @RequestBody CrearUsuarioDTO dto) {        
        return service.actualizarUsuarioDTO(id, dto);
    }
    

    
    
}
