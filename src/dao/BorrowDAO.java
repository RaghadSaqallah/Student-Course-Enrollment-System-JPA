/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import config.JPAUtil;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityNotFoundException;
import javax.persistence.NoResultException;
import models.Borrow;

//solution start line 102
/**
 *
 * @author aya
 */
public class BorrowDAO {

    public List<Borrow> findAll() {

        EntityManager em = null;
        try {
            em = JPAUtil.getEntityManager();
            return em.createQuery("Select b from Borrow b", Borrow.class).getResultList();
        } finally {
            em.close();
        }

    }

    public boolean insertOne(Borrow b) {
        EntityManager em = null;
        try {
            em = JPAUtil.getEntityManager();
            em.getTransaction().begin();
            em.persist(b);  // new state -> managed state
            em.getTransaction().commit();
            return true;
        } catch (Exception ex) {
            return false;
        } finally {
            em.close();  // managed state -> detached state
        }
    }

    public boolean updateOne(Borrow b) { //detached state
        EntityManager em = null;
        try {
            em = JPAUtil.getEntityManager();
            em.getTransaction().begin();
            em.merge(b); // any value changed will changed in data base   //detached state ->  managed state 
            em.getTransaction().commit();
            return true;
        } catch (Exception ex) {
            return false;
        } finally {
            em.close();
        }

    }

    public boolean deleteOne(Borrow b) { //detached state
        EntityManager em = null;
        try {
            em = JPAUtil.getEntityManager();
            em.getTransaction().begin();
            em.merge(b);  //detached state -> managed state
            em.remove(b);
            em.getTransaction().commit();
            return true;
        } catch (Exception ex) {
            return false;
        } finally {
            em.close();
        }
    }

    public List<Borrow> getBorrowed() {
        EntityManager em = null;
        try {
            em = JPAUtil.getEntityManager();
            return em.createQuery("select b from Borrow b where b.status = false", Borrow.class).getResultList();
        } finally {
            em.close();
        }

    }
//

    public Borrow searchById(Integer stdId, Integer bookID) {

        EntityManager em = null;
        try {

            em = JPAUtil.getEntityManager();
            return em.createQuery("select b from Borrow b where b.student.studentId= :studentID AND b.book.bookId= :bookID", Borrow.class)
                    .setParameter("studentID", stdId)
                    .setParameter("bookID", bookID).getSingleResult();

        } finally {
            em.close();
        }

    }
}
