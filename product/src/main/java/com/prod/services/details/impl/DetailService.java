package com.prod.services.details.impl;

import com.prod.JPARepositories.details.DetailRepository;
import com.prod.models.details.Detail;
import com.prod.services.details.IDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

import static com.prod.JPARepositories.details.DetailRepository.Specs.*;

@Service
public class DetailService implements IDetailService {
    @Autowired
    private DetailRepository repository;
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
    public void deleteDetailById(int id) {
        repository.deleteById(id);
    }

    @Override
    public void deleteDetail(Detail detail) {
        repository.delete(detail);
    }
}
