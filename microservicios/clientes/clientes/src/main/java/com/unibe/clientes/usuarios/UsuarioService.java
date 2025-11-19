package com.unibe.clientes.usuarios;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UsuarioService {
    //Inyectar dependencias

    private final UsuarioRepository usuarioRepository;

    public List<Usuarios> findAll(){
        return usuarioRepository.findAll();
    }

    public Usuarios save(Usuarios entity){
        return usuarioRepository.save(entity);
        }

}
