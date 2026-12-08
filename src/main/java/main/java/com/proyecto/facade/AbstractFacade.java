/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main.java.com.proyecto.facade;

import jakarta.persistence.EntityManager;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import main.java.com.resourses.JPAUtil;

/**
 *
 * @author Jorge
 */
public abstract class AbstractFacade<T> implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private Class<T> entityClass;

    public AbstractFacade(Class<T> entityClass) {
        this.entityClass = entityClass;
    }

    //un objeto por ID
    public T find(Object id) {

        EntityManager entityManager = JPAUtil.createEntityManager();

        try {
            return entityManager.find(entityClass, id);

        } finally {
            entityManager.close();
        }
    }
    
    //crear
    public void create(T entity) {

        EntityManager entityManager = JPAUtil.createEntityManager();

        try {
            entityManager.getTransaction().begin();

            entityManager.persist(entity);

            entityManager.getTransaction().commit();

        } catch (Exception e) {

            if (entityManager.getTransaction().isActive()) {
                entityManager.getTransaction().rollback();
            }

            throw e;

        } finally {
            entityManager.close();
        }
    }
    //actualizaer
    public void update(T entity) {

        EntityManager entityManager = JPAUtil.createEntityManager();

        try {
            entityManager.getTransaction().begin();

            entityManager.merge(entity);

            entityManager.getTransaction().commit();

        } catch (Exception e) {

            if (entityManager.getTransaction().isActive()) {
                entityManager.getTransaction().rollback();
            }

            throw e;

        } finally {
            entityManager.close();
        }
    }
    //eliminar
    public void delete(T entity) {

        EntityManager entityManager = JPAUtil.createEntityManager();

        try {
            entityManager.getTransaction().begin();

            entityManager.remove(
                    entityManager.merge(entity)
            );

            entityManager.getTransaction().commit();

        } catch (Exception e) {

            if (entityManager.getTransaction().isActive()) {
                entityManager.getTransaction().rollback();
            }

            throw e;

        } finally {
            entityManager.close();
        }
    }
    //encontrar todos
    public List<T> findAll() {

        EntityManager entityManager = JPAUtil.createEntityManager();

        try {
            return entityManager
                    .createQuery(
                            "SELECT e FROM " + entityClass.getSimpleName() + " e",
                            entityClass
                    )
                    .getResultList();

        } finally {
            entityManager.close();
        }
    }
    
    //Consultas JPQL
    public List<T> findWithQuery(String jpql, Map<String, Object> parameters) {

        EntityManager entityManager = JPAUtil.createEntityManager();

        try {

            var query = entityManager.createQuery(jpql, entityClass);

            for (Map.Entry<String, Object> parameter : parameters.entrySet()) {
                query.setParameter(
                        parameter.getKey(),
                        parameter.getValue()
                );
            }

            return query.getResultList();

        } finally {
            entityManager.close();
        }
    }
    //varios objetos por parametros - max o firt result
    public <R> List<R> findQuery(String jpql,Class<R> resultClass,Map<String, Object> parameters,int firstResult,int maxResults) {

        EntityManager entityManager = JPAUtil.createEntityManager();

        try {

            var query = entityManager.createQuery(jpql, resultClass);

            for (Map.Entry<String, Object> parameter : parameters.entrySet()) {
                query.setParameter(
                        parameter.getKey(),
                        parameter.getValue()
                );
            }

            query.setFirstResult(firstResult);
            query.setMaxResults(maxResults);

            return query.getResultList();

        } finally {
            entityManager.close();
        }
    }
    //encontrar objeto por jpql
    public <R> R findSingle(String jpql,Class<R> resultClass,Map<String, Object> parameters) {

        EntityManager entityManager = JPAUtil.createEntityManager();

        try {

            var query = entityManager.createQuery(jpql, resultClass);

            for (Map.Entry<String, Object> parameter : parameters.entrySet()) {
                query.setParameter(
                        parameter.getKey(),
                        parameter.getValue()
                );
            }

            return query.getResultStream()
                    .findFirst()
                    .orElse(null);

        } finally {
            entityManager.close();
        }
    }
    
    public Long countQuery(String jpql, Map<String, Object> parameters){
        
        EntityManager entityManager = JPAUtil.createEntityManager();
        Long conteo = 0L; 
        
        try{
            var query = entityManager.createQuery(jpql, Long.class);
            
            for (Map.Entry<String, Object> parameter : parameters.entrySet()) {
                query.setParameter(
                        parameter.getKey(),
                        parameter.getValue()
                );
            }
            
            conteo = query.getSingleResult();
            
        }finally {
            entityManager.close();
        }
        return conteo;
    }
}
