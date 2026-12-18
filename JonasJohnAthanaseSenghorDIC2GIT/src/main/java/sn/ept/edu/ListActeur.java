package sn.ept.edu;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;

import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class ListActeur {
    public static void main(String[] args) {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("entreprise");
        EntityManager em = emf.createEntityManager();

        String query = "select a from Actor a";

        TypedQuery<Actor> actors = em.createQuery(query, Actor.class);

        List<Actor> lesActeurs = actors.getResultList();

        for (Actor lesActeur : lesActeurs) {
            System.out.println(lesActeur);
        }


        em.close();

        emf.close();


    }
}