package com.example.FrankySabado.modelos;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name="grupos")
public class Grupo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "nombre", nullable = false, unique = false)
    private String nombre;
    @Column(name = "materiaId", nullable = true, unique = false)
    private Integer materia_id;
    @Column(name = "semestre", nullable = false, unique = false)
    private Integer semestre;

    @OneToMany(mappedBy = "grupo")
    @JsonManagedReference(value = "relaciongrupoasistencia")
    private ArrayList<Asistencia> asistencias;

    @OneToMany(mappedBy = "grupo")
    @JsonManagedReference(value = "relaciongrupoestudiante")
    private ArrayList<Estudiante> estudiantes;

    public Grupo() {
    }

    public Grupo(Integer id, String nombre, Integer materia_id, Integer semestre, ArrayList<Asistencia> asistencias, ArrayList<Estudiante> estudiantes) {
        this.id = id;
        this.nombre = nombre;
        this.materia_id = materia_id;
        this.semestre = semestre;
        this.asistencias = asistencias;
        this.estudiantes = estudiantes;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getMateria_id() {
        return materia_id;
    }

    public void setMateria_id(Integer materia_id) {
        this.materia_id = materia_id;
    }

    public Integer getSemestre() {
        return semestre;
    }

    public void setSemestre(Integer semestre) {
        this.semestre = semestre;
    }

    public ArrayList<Asistencia> getAsistencias() {
        return asistencias;
    }

    public void setAsistencias(ArrayList<Asistencia> asistencias) {
        this.asistencias = asistencias;
    }

    public ArrayList<Estudiante> getEstudiantes() {
        return estudiantes;
    }

    public void setEstudiantes(ArrayList<Estudiante> estudiantes) {
        this.estudiantes = estudiantes;
    }
}
