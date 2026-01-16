import Clases.Persona;
import Clases.Telefonos;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.ArrayList;
import java.util.List;

public class Querys {

    static void main() {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("UnidadPersonas");
        EntityManager em = emf.createEntityManager();

        //Coger un solo elemento por la ID

        Persona p1 = em.find(Persona.class, 1l);
        System.out.println("Persona: " + p1.getNombre());

        //Listado filtrado por algún criterio (WHERE)

        List<Persona> juanes = em.createQuery(
                "SELECT p FROM Persona p WHERE p.nombre = :nombre ", Persona.class)
                .setParameter("nombre", "Juan")
                .getResultList();

        for (Persona juanesitos : juanes){
            System.out.println(juanesitos.getNombre());
        }

        System.out.println("-----------------------------------------------");


        List<Persona> ordenados = em.createQuery(
                        "SELECT p FROM Persona p ORDER BY p.nombre ASC ", Persona.class)
                .getResultList();

        for (Persona ordenaditos : ordenados){
            System.out.println(ordenaditos.getNombre());
        }

        System.out.println("-----------------------------------------------");


        List<Persona> entre = em.createQuery(
                        "SELECT p FROM Persona p WHERE p.edad BETWEEN :n1 And :n2 ", Persona.class)
                .setParameter("n1", 19)
                .setParameter("n2", 21)
                .getResultList();

        for (Persona entresitos : entre){
            System.out.println(entresitos.getNombre());
        }

        System.out.println("-----------------------------------------------");

        List<Persona> entre1 = em.createQuery(
                        "SELECT p FROM Persona p WHERE p.nombre LIKE :patron ", Persona.class)
                .setParameter("patron", "" +
                        "%a%")
                .getResultList();

        for (Persona entresitos : entre1){
            System.out.println(entresitos.getNombre());
        }

        System.out.println("-----------------------------------------------");

        Long cantidad = em.createQuery(
                        "SELECT COUNT(p) FROM Persona p WHERE p.nombre LIKE :patron ", Long.class)
                .setParameter("patron", "%a%")
                .getSingleResult();

        System.out.println("Hay " + cantidad + " nombres que contienen una A");

        System.out.println("-----------------------------------------------");

        List<Persona> personas = em.createQuery(
                "SELECT DISTINCT p FROM Persona p JOIN Telefonos t ", Persona.class)
                .getResultList();

        for(Persona persona : personas){
            System.out.println("Persona: " + persona.getNombre());
            for (Telefonos telefonos : persona.getTelefonos()){
                System.out.println("\t Telefono: " + telefonos.getNumero());
            }
        }

        List<Persona> personas2 = em.createQuery(
                        "SELECT DISTINCT p FROM Persona p JOIN Telefonos t ", Persona.class)
                .getResultList();

        for(Persona persona : personas){
            System.out.println("Persona: " + persona.getNombre());
            for (Telefonos telefonos : persona.getTelefonos()){
                System.out.println("\t Telefono: " + telefonos.getNumero());
            }
        }










    }
}
