package com.soff.libreria_autonoma_soff.service;

import com.soff.libreria_autonoma_soff.model.Autor;
import com.soff.libreria_autonoma_soff.repository.AutorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AutorService {

    @Autowired
    private AutorRepository autorRepository;

    public List<Autor> obtenerTodo(){
        return autorRepository.findAll();
    }

    public Optional<Autor> buscarPorId(Long id){
        return autorRepository.findById(id);
    }

    public Autor crearAutor(Autor autor){
        return autorRepository.save(autor);
    }

    public boolean eliminar(Long id){

        if(autorRepository.existsById(id)){
            autorRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Optional<Autor> actualizar(Long id, Autor autorActualizado){

        return autorRepository.findById(id).map(a -> {
            a.setNombre(autorActualizado.getNombre());
            a.setApellido(autorActualizado.getApellido());
            a.setNacionalidad(autorActualizado.getNacionalidad());
            return autorRepository.save(a);
        });
    }
}