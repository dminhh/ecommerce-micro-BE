package com.prod.services.details;

import com.prod.models.details.Season;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface ISeasonService {
    //create
    Season createSeason(Season season);
    List<Season> createSeasons(List<Season> seasons);
    //get
    Optional<Season> getSeasonById(int id);
    List<Season> getAllSeasons();
    List<Season> getSeasonsByYear(int year);
    //delete
    void deleteSeasonById(int id);
    void deleteSeasonsByYear(int year);
    void deleteSeason(Season season);
}
