package com.prod.services.details.impl;

import com.prod.JPARepositories.details.DetailRepository;
import com.prod.models.details.Detail;
import com.prod.services.ServicePage;
import com.prod.services.details.IDetailService;
import com.prod.utils.ConvertListPage;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

import static com.prod.JPARepositories.details.DetailRepository.Specs.*;

@Service
public class DetailService extends ServicePage<Detail> implements IDetailService {
    @Autowired
    private DetailRepository repository;
    @PersistenceContext
    private EntityManager em;
    @Autowired
    private ConvertListPage<Detail> convertListPage;

    @Override
    public Detail createDetail(Detail detail) {
        return repository.save(detail);
    }

    @Override
    public Optional<Detail> getDetailById(int id) {
        return repository.findById(id);
    }

    @Override
    public Optional<Detail> getDetailByProductId(int productId) {
        return repository.findOne(byProductId(productId));
    }

    @Override
    public List<Detail> getDetailsByCategoryId(int categoryId) {
        return repository.findAll(byCategoryId(categoryId));
    }

    @Override
    public List<Detail> getDetailsBySeasonId(int seasonId) {
        return repository.findAll(bySeasonId(seasonId));
    }

    @Override
    public Page<Detail> getPageDetailsByCategoryId(int category_id, int page, int size, String sortField, String sortDirect) {
        if (category_id == 0) return getPageWithoutCondition(page, size, sortField, sortDirect, Detail.class);
        return getPageWithConditionHasType("category_id", category_id, page, size, sortField, sortDirect, Detail.class);
    }

    @Override
    public Page<Detail> getPageDetailsBySeasonId(int seasonId, int page, int size, String sortField, String sortDirect) {
        if (seasonId == 0) return getPageWithoutCondition(page, size, sortField, sortDirect, Detail.class);
        return getPageWithConditionHasType("season_id", seasonId, page, size, sortField, sortDirect, Detail.class);
    }

    @Override
    public Page<Detail> getPageDetailsByPageWithMultiCondition(int page, int size, int cate, int season, List<Integer> label, String sortField, String sortDirection) {
        return getPageWithMultiCondition(cate, season, label, sortField, sortDirection, page, size);
    }


    @Override
    public void deleteDetailById(int id) {
        repository.deleteById(id);
    }

    @Override
    public void deleteDetail(Detail detail) {
        repository.delete(detail);
    }
}
