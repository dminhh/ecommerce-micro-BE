package com.prod.facades;

import com.common.DTO.ResponseObject;
import com.prod.facades.DTO.SeasonDTO;
import com.prod.models.details.Season;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ISeasonFacade {
    ResponseObject<Season> createSeason(SeasonDTO seasonDTO);
    ResponseObject<Season> getSeasonById(SeasonDTO seasonDTO);
    ResponseObject<Page<Season>> getAllSeasons(int page, int size);
    ResponseObject<Page<Season>> getAllSeasonsByYear(SeasonDTO seasonDTO, int page, int size);
    ResponseObject<Boolean> deleteSeason(SeasonDTO seasonDTO);
}
