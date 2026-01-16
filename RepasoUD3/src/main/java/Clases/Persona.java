package Clases;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "personas")
public class Persona {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombres")
    private String nombre;
    @Column(name = "apellidos")
    private String apellido;
    private int edad;
    private String email;
    private String telefono;
    private String direccion;

    @OneToMany(mappedBy = "persona", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<Telefonos> persona_telefono;

    @ManyToMany (
            cascade = {
                CascadeType.PERSIST,
                CascadeType.MERGE
            }
    )
    @JoinTable(
            name = "Persona_Proyecto",
            joinColumns = @JoinColumn(name = "ID_Persona"),
            inverseJoinColumns = @JoinColumn(name = "ID_Proyecto")
    )
    private List<Proyecto> proyectos;

    public Persona() {
        super();
    }

    public Persona(Long id, String nombre, String apellido, int edad, String email, String telefono, String direccion, List<Telefonos> persona_telefono, List<Proyecto> proyectos) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.email = email;
        this.telefono = telefono;
        this.direccion = direccion;
        this.persona_telefono = persona_telefono;
        this.proyectos = proyectos;
    }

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

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public List<Telefonos> getTelefonos() {
        return persona_telefono;
    }

    public void setTelefonos(List<Telefonos> telefonos) {
        this.persona_telefono = telefonos;
    }

    public List<Telefonos> getPersona_telefono() {
        return persona_telefono;
    }

    public void setPersona_telefono(List<Telefonos> persona_telefono) {
        this.persona_telefono = persona_telefono;
    }

    public List<Proyecto> getProyectos() {
        return proyectos;
    }

    public void setProyectos(List<Proyecto> proyectos) {
        this.proyectos = proyectos;
    }

    //Metodos Helper

    public void addProyecto(Proyecto proyecto){
        this.proyectos.add(proyecto);
        proyecto.getPersonas().add(this);
    }

    public void removeProyecto(Proyecto proyecto){
        this.proyectos.remove(proyecto);
        proyecto.getPersonas().remove(this);
    }

    public void addTelefono(Telefonos telefonos){
        this.persona_telefono.add(telefonos);
        telefonos.setPersona(this);
    }

    public void removeTelefonos(Telefonos telefonos){
        this.persona_telefono.remove(telefonos);
        telefonos.setPersona(null);
    }



    @Override
    public int hashCode() {
//simplificacion
        return nombre.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
//simplificacion
        Persona nueva= (Persona)obj;
        return nueva.getNombre().equals(this.getNombre());

    }
}
