package Clases;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Proyecto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    @ManyToMany(mappedBy = "proyectos")
    private List<Persona> personas;

    public Proyecto(Long id, String nombre, List<Persona> personas) {
        this.id = id;
        this.nombre = nombre;
        this.personas = personas;
    }

    public Proyecto(Long id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public Proyecto() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Persona> getPersonas() {
        return personas;
    }

    public void setPersonas(List<Persona> personas) {
        this.personas = personas;
    }

    //Metodos Helper

    public void removePersona(Persona persona){
        this.personas.remove(persona);
        persona.getProyectos().remove(this);
    }

    public void addPersona(Persona persona){
        this.personas.add(persona);
        persona.getProyectos().add(this);
    }
}
