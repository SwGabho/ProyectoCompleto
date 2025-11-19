package com.unibe.clientes.usuarios;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/usuarios")
@RequiredArgsConstructor

public class UsuarioController {
    private final UsuarioService usuarioService;

    @GetMapping
    public List<Usuarios> findAll(){
        return usuarioService.findAll();
    }

    @PostMapping
    public Usuarios save(@RequestBody Usuarios entity){
        return usuarioService.save(entity);
    }
    
}
