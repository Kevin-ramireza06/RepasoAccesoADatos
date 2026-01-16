import Clases.Persona;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.ArrayList;


public class PruebaPersistir {

    public static void main() {
        Persona yo = new Persona(null, "Juan", "Perez", 20, "juan2@gmail.com", "555-1234", "Calle 123", new ArrayList<>(), new ArrayList<>());
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("UnidadPersonas");
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();
            em.persist(yo);
            em.getTransaction().commit();
        }catch (Exception e) {
            e.printStackTrace();
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
        } finally {
            em.close();
            emf.close();
        }
    }
}
