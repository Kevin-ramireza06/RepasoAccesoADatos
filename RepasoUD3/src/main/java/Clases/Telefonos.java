package Clases;

import jakarta.persistence.*;

@Entity
public class Telefonos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String numero;

    @ManyToOne
    @JoinColumn(name = "persona_telefono")
    private Persona persona;

    public Telefonos(Long id, String numero, Persona persona) {
        this.id = id;
        this.numero = numero;
        this.persona = persona;
    }

    public Telefonos(){

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public Persona getPersona() {
        return persona;
    }

    public void setPersona(Persona persona) {
        this.persona = persona;
    }
}
