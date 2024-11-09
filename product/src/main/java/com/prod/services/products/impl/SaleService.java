package com.prod.services.products.impl;

import com.prod.JPARepositories.products.SaleRepository;
import com.prod.models.products.Sale;
import com.prod.services.products.ISaleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static com.prod.JPARepositories.products.SaleRepository.Specs.*;

@Service
public class SaleService implements ISaleService {
    @Autowired
    private SaleRepository saleRepository;

    @Override
    public Sale createSale(Sale sale) {
        if (sale.getCreate_at() != sale.getUpdate_at()) {
            sale.setUpdate_at(LocalDateTime.now());
        }
        return saleRepository.save(sale);
    }

    @Override
    public Optional<Sale> getSaleById(int id) {
        return saleRepository.findById(id);
    }

    @Override
    public List<Sale> getSalesBySeasonId(int seasonId) {
        return saleRepository.findAll(bySeasonId(seasonId));
    }

    @Override
    public List<Sale> getSalesByValueGreaterThan(int value) {
        return saleRepository.findAll(byValueGreaterThan(value));
    }

    @Override
    public List<Sale> getSalesByValueLessThan(int value) {
        return saleRepository.findAll(byValueLessThan(value));
    }

    @Override
    public List<Sale> getSalesByValueInRange(int min, int max) {
        return saleRepository.findAll(byValueInRange(min, max));
    }

    @Override
    public Sale updateSale(Sale sale) {
        return null;
    }

    @Override
    public void deleteSaleById(int id) {
        saleRepository.deleteById(id);
    }

    @Override
    public void deleteSaleBySeasonId(int seasonId) {
        saleRepository.delete(bySeasonId(seasonId));
    }
}
