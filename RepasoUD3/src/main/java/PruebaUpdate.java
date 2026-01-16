import Clases.Persona;
import Clases.Telefonos;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.ArrayList;

public class PruebaUpdate {

    static void main() {
        //Clases.Persona yoActualizado = new Clases.Persona(1L, "Juan Esteban", "Perez", 20, "juan@gmail.com", "555-1234", "Calle 123");
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("UnidadPersonas");
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            Persona yoNuevo = em.find(Persona.class , 1L);

            yoNuevo.setNombre("Juan Esteban");

            em.merge(yoNuevo);

            em.getTransaction().commit();

        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }

    public static class PruebaOTM {

        static void main() {

            EntityManagerFactory emf = Persistence.createEntityManagerFactory("UnidadPersonas");
            EntityManager em = emf.createEntityManager();

            ArrayList<Telefonos> misTelefonos= new ArrayList<Telefonos>();

            Persona yo = new Persona(null, "Kevin", "Ramirez", 20, "kevin2@gmail.com", "555-1234", "Calle 123", misTelefonos, new ArrayList<>() );

            Telefonos tel1 = new Telefonos(null, "123-456", yo);
            Telefonos tel2 = new Telefonos(null, "123-459", yo);
            Telefonos tel3 = new Telefonos(null, "123-450", yo);

            misTelefonos.add(tel1);
            misTelefonos.add(tel2);
            misTelefonos.add(tel3);

            yo.setTelefonos(misTelefonos);

            try {
                em.getTransaction().begin();
                em.persist(yo);
                System.out.println("Furolo");
                em.getTransaction().commit();
            } catch (RuntimeException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
