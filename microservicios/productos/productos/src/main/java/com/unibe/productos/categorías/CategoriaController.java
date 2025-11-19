package com.unibe.productos.categorías;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/api/categorias")
@RequiredArgsConstructor

public class CategoriaController {
    public final CategoriaService categoriaService;

    //Metodo consultar todo
    @GetMapping
    public List<Categoria> findAll(){
        return categoriaService.findAll();
    }

    @PostMapping
    public Categoria save(@RequestBody Categoria entity){
        return categoriaService.save(entity);
    }


}
    

    


