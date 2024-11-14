package com.prod.facades;

import com.common.DTO.ResponseObject;
import com.prod.facades.DTO.SeasonDTO;
import com.prod.models.details.Season;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ISeasonFacade {
    ResponseObject<Season> createSeason(SeasonDTO seasonDTO);
    ResponseObject<Season> getSeasonById(SeasonDTO seasonDTO);
    ResponseObject<List<Season>> getAllSeasons();
    ResponseObject<List<Season>> getAllSeasonsByYear(SeasonDTO seasonDTO);
    ResponseObject<Boolean> deleteSeason(SeasonDTO seasonDTO);
}
