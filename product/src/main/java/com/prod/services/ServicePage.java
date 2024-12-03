package com.prod.services;

import com.prod.models.details.Detail;
import com.prod.models.products.Label_Product;
import com.prod.utils.ConvertListPage;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
public abstract class ServicePage<T> {
    @PersistenceContext
    private EntityManager em;
    @Autowired
    private ConvertListPage<T> convertListPage;

    //    public Page<T> getPageWithConditionHasId(String conditional, int id, int page, int size, Class<T> clazz) {
//        CriteriaBuilder cb = em.getCriteriaBuilder();
//        CriteriaQuery<T> cq = cb.createQuery(clazz);
//        Root<T> root = cq.from(clazz);
//        Predicate predicate = cb.equal(root.get(conditional), id);
//        cq.where(predicate);
//        TypedQuery<T> query = getTypedQuery(cq, page, size);
//        List<T> result = query.getResultList();
//        return convertListPage.listToPage(result, page, size);
//    }
    public <V> Page<T> getPageWithConditionHasType(String conditional, V c, int page, int size, Class<T> clazz) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<T> cq = cb.createQuery(clazz);
        Root<T> root = cq.from(clazz);
        Predicate predicate = cb.equal(root.get(conditional), c);
        cq.where(predicate);
        TypedQuery<T> query = getTypedQuery(cq, page, size);
        List<T> result = query.getResultList();
        return convertListPage.listToPage(result, page, size);
    }
    public <V> Page<T> getPageWithConditionLike(String conditional, String key, int page, int size, Class<T> clazz) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<T> cq = cb.createQuery(clazz);
        Root<T> root = cq.from(clazz);
        Predicate predicate = cb.like(root.get(conditional), "%" + key + "%");
        cq.where(predicate);
        TypedQuery<T> query = getTypedQuery(cq, page, size);
        List<T> result = query.getResultList();
        return convertListPage.listToPage(result, page, size);
    }

    public Page<T> getPageWithoutCondition(int page, int size, Class<T> clazz) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<T> cq = cb.createQuery(clazz);
        Root<T> root = cq.from(clazz);
        TypedQuery<T> query = getTypedQuery(cq, page, size);
        List<T> result = query.getResultList();
        return convertListPage.listToPage(result, page, size);
    }

    /*
     * Chi lay ra o Detail
     * */
    public Page<Detail> getPageWithMultiCondition(int cate, int season, List<Integer> label, String sortDirect
            , int page, int size) {
        ConvertListPage<Detail> clp = new ConvertListPage<>();
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Detail> cq = cb.createQuery(Detail.class);
        Root<Detail> root = cq.from(Detail.class);
        List<Predicate> predicates = new ArrayList<>();
        if (cate != 0) {
            predicates.add(cb.equal(root.get("category_id"), cate));
        }
        if (season != 0) {
            predicates.add(cb.equal(root.get("season_id"), season));
        }
        List<Integer> resultLabels;
        //label
        if (label != null && !label.isEmpty()) {
            CriteriaQuery<Label_Product> cqLabel = cb.createQuery(Label_Product.class);
            Root<Label_Product> rootLabel = cqLabel.from(Label_Product.class);
            Predicate labelPredicate = rootLabel.get("label_id").in(label);
            for (int labelId : label) {
                log.error(labelId + "");
            }
            cqLabel.where(labelPredicate);
            TypedQuery<Label_Product> queryLabel = em.createQuery(cqLabel);
//            queryLabel.setFirstResult((page - 1) * size);
//            queryLabel.setMaxResults(size);
            resultLabels = queryLabel.getResultList().stream().map(Label_Product::getProduct_id).toList();
        } else {
            resultLabels = new ArrayList<>();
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
        TypedQuery<Detail> query = em.createQuery(cq);
        query.setFirstResult((page - 1) * size);
        query.setMaxResults(size);
        List<Detail> result = query.getResultList();
        if (!resultLabels.isEmpty()) {
            List<Detail> res = result.stream()
                    .filter(detail -> resultLabels.contains(detail.getProduct_id()))
                    .toList();
            return clp.listToPage(res, page, size);
        }
        return clp.listToPage(result, page, size);
    }

    private TypedQuery<T> getTypedQuery(CriteriaQuery<T> criteriaQuery, int page, int size) {
        TypedQuery<T> query = em.createQuery(criteriaQuery);
        query.setFirstResult((page - 1) * size);
        query.setMaxResults(size);
        return query;
    }

}
