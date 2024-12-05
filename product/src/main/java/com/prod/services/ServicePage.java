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

import static com.prod.JPARepositories.details.DetailRepository.Specs.byCategoryId;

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

    public <V> Page<T> getPageWithConditionHasTypeGreater(String conditional, V c, int page, int size, String sortField,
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

    public <V> Page<T> getPageWithConditionHasTypeSmaller(String conditional, V c, int page, int size, String sortField,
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

    public <V> Page<T> getPageWithConditionHasTypeInRange(String conditional, V c, int page, int size, String sortField,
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
        return em.createQuery(countQuery).getSingleResult();
    }


    /*
     * Chi lay ra o Detail
     * */
    public Page<Detail> getPageWithMultiCondition(int cate, int season, List<Integer> label, String sortField, String sortDirect,
            int page, int size) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Detail> cq = cb.createQuery(Detail.class);
        Root<Detail> root = cq.from(Detail.class);
        List<Predicate> predicates = new ArrayList<>();
        List<Predicate> countPredicates = new ArrayList<>();
        if (cate != 0) {
            predicates.add(cb.equal(root.get("category_id"), cate));
            countPredicates.add(cb.equal(root.get("category_id"), season));
        }
        if (season != 0) {
            predicates.add(cb.equal(root.get("season_id"), season));
            countPredicates.add(cb.equal(root.get("season_id"), season));
        }
        //label
        if (label != null && !label.isEmpty()) {
            CriteriaQuery<Label_Product> cqLabel = cb.createQuery(Label_Product.class);
            Root<Label_Product> rootLabel = cqLabel.from(Label_Product.class);
            Predicate labelPredicate = rootLabel.get("label_id").in(label);
            cqLabel.where(labelPredicate);
            List<Integer> resultLabels = em.createQuery(cqLabel)
                    .getResultList().stream().map(Label_Product::getProduct_id).toList();
            if (!resultLabels.isEmpty()) {
                predicates.add(root.get("product_id").in(resultLabels));
                countPredicates.add(root.get("product_id").in(resultLabels));
            }
        }
        switch (sortDirect) {
            case "asc", "incr" -> {
                cq.orderBy(cb.asc(root.get("product_id")));
            }
            case "desc" -> {
                cq.orderBy(cb.desc(root.get("product_id")));
            }
        }
        cq.where(predicates.toArray(new Predicate[0]));

        CriteriaQuery<Long> countQuery = cb.createQuery(Long.class);
        Root<Detail> countRoot = countQuery.from(Detail.class);
        countQuery.select(cb.countDistinct(countRoot));
        for (Predicate predicate : predicates) {
            log.error(predicate.toString());
        }
        countQuery.where(countPredicates.toArray(new Predicate[0]));
        //loi o dong nay
        long total = em.createQuery(countQuery).getSingleResult();

        TypedQuery<Detail> query = em.createQuery(cq);
        query.setFirstResult((page - 1) * size);
        query.setMaxResults(size);
        List<Detail> result = query.getResultList();

        Pageable pageable = PageRequest.of(page, size, getSortDirect(sortDirect), sortField);

        return new PageImpl<>(result, PageRequest.of(page, size), total);
    }

    private TypedQuery<T> getTypedQuery(CriteriaQuery<T> criteriaQuery, int page, int size) {
        TypedQuery<T> query = em.createQuery(criteriaQuery);
        query.setFirstResult((page - 1) * size);
        query.setMaxResults(size);
        return query;
    }
    private Sort.Direction getSortDirect(String direct) {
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
