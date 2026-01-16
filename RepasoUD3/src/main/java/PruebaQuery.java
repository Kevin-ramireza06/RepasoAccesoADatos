import Clases.Persona;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.List;

public class PruebaQuery {

    static void main() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("UnidadPersonas");
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            List<Persona> lista = em.createQuery("SELECT p FROM Clases.Persona p", Persona.class)
                    //Se tiene que hacer el select del objeto, no de la tabla en JPQL
                    .getResultList();

            for (Persona persona : lista){
                System.out.println(persona.getNombre());
            }

            em.getTransaction().commit();
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }
}
