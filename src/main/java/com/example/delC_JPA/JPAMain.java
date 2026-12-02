package com.example.delC_JPA;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.PersistenceConfiguration;

public class JPAMain {
    static void main () {

        PersistenceConfiguration config = new PersistenceConfiguration("mysql")
                .managedClass(Pet.class)
                .managedClass(Species.class)
                .property("hibernate.show_sql", "true")
                .property("hibernate.format_sql", "true")
                .property("hibernate.highlight_sql","true")
                .property("jakarta.persistence.jdbc.url",System.getenv("MYSQL_URL"))
                .property("jakarta.persistence.jdbc.user", System.getenv("MYSQL_USER"))
                .property("jakarta.persistence.jdbc.password", System.getenv("MYSQL_PASS"));

        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory(config);
             EntityManager em = emf.createEntityManager()) {

            var pet = em.find(Pet.class, 1);
            IO.println(pet.getId() + " is named " + pet.getPetName());

            var pets = em.createQuery("""
                select p from Pet p 
                join fetch p.species
                """, Pet.class)
                    .getResultList();

            pets.forEach(IO::println);

        }

    }
}
