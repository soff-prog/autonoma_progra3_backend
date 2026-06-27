package com.soff.libreria_autonoma_soff.service;


import com.soff.libreria_autonoma_soff.model.Perfil;
import com.soff.libreria_autonoma_soff.repository.PerfilRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PerfilService {

    @Autowired
    private PerfilRepository perfilRepository;

    public List<Perfil> obtenerTodo(){
        return perfilRepository.findAll();
    }

    public Optional<Perfil> buscarPorId(Long id){
        return perfilRepository.findById(id);
    }

    public Perfil crearPerfil(Perfil perfil){
        return perfilRepository.save(perfil);
    }

    public boolean eliminar(Long id){
        if(perfilRepository.existsById(id)){
            perfilRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Optional<Perfil> actualizar(Long id, Perfil perfilActualizado){
        return perfilRepository.findById(id).map(p -> {
            p.setBiografia(perfilActualizado.getBiografia());
            p.setFechaNacimiento(perfilActualizado.getFechaNacimiento());
            return perfilRepository.save(p);
        });
    }
}