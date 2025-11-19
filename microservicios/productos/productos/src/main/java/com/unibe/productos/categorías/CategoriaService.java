package com.unibe.productos.categorías;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor

public class CategoriaService {
    //Inyección de dependencias
    private final CategoriaRepository categoriaRepository;

    //Método seleccionar todo
    public List<Categoria> findAll(){
        return categoriaRepository.findAll();
    }

    //Método Guardar una Categoría
    public Categoria save(Categoria entity){
        return categoriaRepository.save(entity);
    }

    
}
