package PruebaManyToMany;

import Clases.Persona;
import Clases.Proyecto;
import Clases.Telefonos;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.ArrayList;
import java.util.List;

public class CRUDMTM {

    static void main() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("UnidadPersonas");
        EntityManager em = emf.createEntityManager();

        List<Proyecto> proyectos = new ArrayList<Proyecto>();
        List<Telefonos> telefonos = new ArrayList<Telefonos>();

        Persona yo = new Persona(
                null,
                "Paco",
                "Gerte",
                20,
                "juan44@gmail.com",
                "555-1234",
                "Calle 123",
                telefonos,
                proyectos
        );

        Proyecto proyecto = em.find(Proyecto.class, 1L);

        proyecto.setNombre("El culo de Marcos");

        em.getTransaction().begin();
        em.merge(proyecto);
        System.out.println("Se cambio el nombre");
        em.getTransaction().commit();
    }
}
