package com.soff.libreria_autonoma_soff.service;

import com.soff.libreria_autonoma_soff.model.Categoria;
import com.soff.libreria_autonoma_soff.repository.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    public List<Categoria> obtenerTodo(){
        return categoriaRepository.findAll();
    }

    public Optional<Categoria> buscarPorId(Long id){
        return categoriaRepository.findById(id);
    }

    public Categoria crearCategoria(Categoria categoria){
        return categoriaRepository.save(categoria);
    }

    public boolean eliminar(Long id){
        if(categoriaRepository.existsById(id)){
            categoriaRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Optional<Categoria> actualizar(Long id, Categoria categoriaActualizada){
        return categoriaRepository.findById(id).map(c -> {
            c.setNombre(categoriaActualizada.getNombre());
            c.setDescripcion(categoriaActualizada.getDescripcion());
            return categoriaRepository.save(c);
        });
    }
}