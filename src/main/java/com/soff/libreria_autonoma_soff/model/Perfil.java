package com.soff.libreria_autonoma_soff.model;


import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


@Entity
@Table(name = "perfiles")
public class Perfil {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @NotBlank(message = "La biografía es obligatoria")
    @Size(max = 255, message = "La biografía no puede superar los 255 caracteres")
    @Column(nullable = false)
    private String biografia;



    @NotBlank(message = "La fecha de nacimiento es obligatoria")
    @Column(nullable = false)
    private String fechaNacimiento;



    // RELACION 1:1

    @OneToOne
    @JoinColumn(name = "autor_id", nullable = false, unique = true)
    @JsonBackReference("autor-perfil")
    private Autor autor;




    public Perfil() {
    }


    public Perfil(Long id, String biografia, String fechaNacimiento, Autor autor) {
        this.id = id;
        this.biografia = biografia;
        this.fechaNacimiento = fechaNacimiento;
        this.autor = autor;
    }



    public Long getId() {
        return id;
    }


    public void setId(Long id) {
        this.id = id;
    }


    public String getBiografia() {
        return biografia;
    }


    public void setBiografia(String biografia) {
        this.biografia = biografia;
    }


    public String getFechaNacimiento() {
        return fechaNacimiento;
    }


    public void setFechaNacimiento(String fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }


    public Autor getAutor() {
        return autor;
    }


    public void setAutor(Autor autor) {
        this.autor = autor;
    }

}