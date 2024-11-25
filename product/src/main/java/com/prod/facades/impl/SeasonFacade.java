package com.prod.facades.impl;

import com.common.DTO.ResponseObject;
import com.prod.facades.DTO.SeasonDTO;
import com.prod.facades.ISeasonFacade;
import com.prod.models.details.Season;
import com.prod.services.details.ISeasonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SeasonFacade implements ISeasonFacade {
    @Autowired
    private ISeasonService seasonService;
    @Override
    public ResponseObject<Season> createSeason(SeasonDTO seasonDTO) {
        Season newSeason = Season.builder()
                .name(seasonDTO.getName())
                .year(seasonDTO.getYear())
                .build();
        return ResponseObject.<Season>builder()
                .data(seasonService.createSeason(newSeason))
                .isSuccess(true)
                .message("Tao season thanh cong")
                .build();
    }

    @Override
    public ResponseObject<Season> getSeasonById(SeasonDTO seasonDTO) {
        Optional<Season> _season = seasonService.getSeasonById(seasonDTO.getId());
        if (_season.isPresent()) {
            return ResponseObject.<Season>builder()
                    .data(_season.get())
                    .isSuccess(true)
                    .message("Lay season thanh cong")
                    .build();
        } else return ResponseObject.<Season>builder()
                .message("Khong tim thay season")
                .build();
    }

    @Override
    public ResponseObject<List<Season>> getAllSeasons() {
        List<Season> seasons = seasonService.getAllSeasons();
        if (!seasons.isEmpty()) {
            return ResponseObject.<List<Season>>builder()
                    .data(seasons)
                    .isSuccess(true)
                    .message("Lay danh sach season thanh cong")
                    .build();
        } else return ResponseObject.<List<Season>>builder()
                .message("Khong tim thay danh sach season")
                .build();
    }

    @Override
    public ResponseObject<List<Season>> getAllSeasonsByYear(SeasonDTO seasonDTO) {
        List<Season> seasons = seasonService.getSeasonsByYear(Integer.parseInt(seasonDTO.getYear()));
        if (!seasons.isEmpty()) {
            return ResponseObject.<List<Season>>builder()
                    .data(seasons)
                    .isSuccess(true)
                    .message("Lay danh sach season thanh cong")
                    .build();
        } else return ResponseObject.<List<Season>>builder()
                .message("Khong tim thay danh sach season")
                .build();
    }

    @Override
    public ResponseObject<Boolean> deleteSeason(SeasonDTO seasonDTO) {
        seasonService.deleteSeasonById(seasonDTO.getId());
        boolean res = seasonService.getSeasonById(seasonDTO.getId()).isPresent();
        return ResponseObject.<Boolean>builder()
                .isSuccess(res)
                .message("Da thuc hien xoa season")
                .build();
    }
}
