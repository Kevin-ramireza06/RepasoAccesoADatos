package PruebaOneToMany;

import Clases.Persona;
import Clases.Proyecto;
import Clases.Telefonos;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.ArrayList;
import java.util.List;

public class PruebaOTM {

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

        Telefonos tel1 = new Telefonos(null, "123-456", yo);
        Telefonos tel2 = new Telefonos(null, "123-789", yo);
        Telefonos tel3 = new Telefonos(null, "123-135", yo);

        telefonos.add(tel1);
        telefonos.add(tel2);
        telefonos.add(tel3);

        em.getTransaction().begin();
        em.persist(yo);
        em.getTransaction().commit();
    }
}
