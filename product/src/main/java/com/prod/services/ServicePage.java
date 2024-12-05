package com.prod.services;

import com.prod.JPARepositories.details.DetailRepository;
import com.prod.models.details.Detail;
import com.prod.models.products.Label_Product;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Slf4j
@Service
public abstract class ServicePage<T> {
    @PersistenceContext
    private EntityManager em;
    @Autowired
    private DetailRepository detailRepository;

    public <V> Page<T> getPageWithConditionHasType(String conditional, V c, int page, int size, String sortField,
                                                   String sortDirect, Class<T> clazz) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<T> cq = cb.createQuery(clazz);
        Root<T> root = cq.from(clazz);
        Predicate predicate = cb.equal(root.get(conditional), c);
        cq.where(predicate);
        sort(cq, cb, root, sortField, sortDirect);
        long total = totalWithPredicate(cb, predicate, clazz);
        TypedQuery<T> query = getTypedQuery(cq, page, size);
        List<T> result = query.getResultList();
        return new PageImpl<>(result, PageRequest.of(page, size), total);
    }

    public <V> Page<T> getPageWithConditionLike(String conditional, String key, int page, int size,
                                                String sortField, String sortDirect, Class<T> clazz) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<T> cq = cb.createQuery(clazz);
        Root<T> root = cq.from(clazz);
        Predicate predicate = cb.like(root.get(conditional), "%" + key + "%");
        cq.where(predicate);
        sort(cq, cb, root, sortField, sortDirect);
        long total = totalWithPredicate(cb, predicate, clazz);
        TypedQuery<T> query = getTypedQuery(cq, page, size);
        List<T> result = query.getResultList();
        return new PageImpl<>(result, PageRequest.of(page, size), total);
    }

    public Page<T> getPageWithoutCondition(int page, int size, String sortField, String sortDirect, Class<T> clazz) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<T> cq = cb.createQuery(clazz);
        Root<T> root = cq.from(clazz);
        sort(cq, cb, root, sortField, sortDirect);
        long total = total(cb, clazz);
        TypedQuery<T> query = getTypedQuery(cq, page, size);
        List<T> result = query.getResultList();
        return new PageImpl<>(result, PageRequest.of(page, size), total);
    }

    private void sort(CriteriaQuery<T> cq, CriteriaBuilder cb, Root<T> root, String sortField, String sortDirect) {
        switch (sortDirect) {
            case "asc", "incr" -> {
                cq.orderBy(cb.asc(root.get(sortField)));
            }
            case "desc" -> {
                cq.orderBy(cb.desc(root.get(sortField)));
            }
        }
    }

    private long total(CriteriaBuilder cb, Class<T> clazz) {
        CriteriaQuery<Long> countQuery = cb.createQuery(Long.class);
        countQuery.select(cb.count(countQuery.from(clazz)));
        return em.createQuery(countQuery).getSingleResult();
    }

    private long totalWithPredicate(CriteriaBuilder cb, Predicate predicates, Class<T> clazz) {
        CriteriaQuery<Long> countQuery = cb.createQuery(Long.class);
        countQuery.select(cb.count(countQuery.from(clazz)));
        countQuery.where(predicates);
        TypedQuery<Long> query = em.createQuery(countQuery);
        return query.getResultList().get(0);
    }

    private TypedQuery<T> getTypedQuery(CriteriaQuery<T> criteriaQuery, int page, int size) {
        TypedQuery<T> query = em.createQuery(criteriaQuery);
        query.setFirstResult((page - 1) * size);
        query.setMaxResults(size);
        return query;
    }
    public Sort.Direction getSortDirect(String direct) {
        switch (direct) {
            case "desc" -> {
                return Sort.Direction.DESC;
            }
            default -> {
                return Sort.Direction.ASC;
            }
        }
    }
}
