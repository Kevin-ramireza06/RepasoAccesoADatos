package PruebaManyToMany;

import Clases.Persona;
import Clases.Proyecto;
import Clases.Telefonos;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.ArrayList;
import java.util.List;

public class PruebaMTM {

    static void main() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("UnidadPersonas");
        EntityManager em = emf.createEntityManager();

        List<Proyecto> proyectos = new ArrayList<Proyecto>();
        List<Telefonos> telefonos = new ArrayList<Telefonos>();

        Persona yo = new Persona(
                null,
                "Juan",
                "Perez",
                20,
                "juan2@gmail.com",
                "555-1234",
                "Calle 123",
                telefonos,
                proyectos
        );

        Proyecto proyecto1 = new Proyecto(null,"Sistema de Ventas");
        Proyecto proyecto2 = new Proyecto(null,"Aplicación Móvil");

        proyectos.add(proyecto1);
        proyectos.add(proyecto2);

        yo.setProyectos(proyectos);

        try {
            em.getTransaction().begin();
            em.persist(yo);
            System.out.println("Furulo");
            em.getTransaction().commit();

        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }
}
