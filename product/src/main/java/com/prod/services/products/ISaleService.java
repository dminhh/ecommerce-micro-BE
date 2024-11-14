package com.prod.services.products;

import com.prod.models.products.Sale;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public interface ISaleService {
    //create
    Sale createSale(Sale sale);
    //get
    Optional<Sale> getSaleById(int id);
    List<Sale> getSalesBySeasonId(int seasonId);
    List<Sale> getSalesByValueGreaterThan(int value);
    List<Sale> getSalesByDateInPass();
    List<Sale> getSalesByDateInFuture();
    List<Sale> getSalesByDateBetween(LocalDateTime start, LocalDateTime end);
    List<Sale> getSalesByNow();
    List<Sale> getSalesByValueLessThan(int value);
    List<Sale> getSalesByValueInRange(int min, int max);
    //update
    Sale updateSale(Sale sale);
    //delete
    void deleteSaleById(int id);
    void deleteSaleBySeasonId(int seasonId);
}
