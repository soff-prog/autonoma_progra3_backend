package com.soff.libreria_autonoma_soff.repository;


import com.soff.libreria_autonoma_soff.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

}