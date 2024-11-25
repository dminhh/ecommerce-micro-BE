package com.prod.controllers;

import com.common.DTO.ResponseObject;
import com.prod.DTO.AccountDTO;
import com.prod.facades.DTO.SeasonDTO;
import com.prod.facades.ISeasonFacade;
import com.prod.models.details.Season;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/season")
public class SeasonController extends Controller<Season> {
    @Autowired
    private ISeasonFacade seasonFacade;

    @Override
    public ResponseEntity<ResponseObject<List<Season>>> notOwners() {
        return ResponseEntity.badRequest().body(
                ResponseObject.<List<Season>>builder()
                        .message(NOT_OWNER)
                        .build()
        );
    }

    @Override
    public ResponseEntity<ResponseObject<List<Season>>> serverErrors() {
        return ResponseEntity.badRequest().body(
                ResponseObject.<List<Season>>builder()
                        .message(SERVER_ERROR)
                        .build()
        );
    }

    @PostMapping("/create")
    public ResponseEntity<ResponseObject<Season>> createSeason(@RequestBody SeasonDTO seasonDTO,
                                                                  HttpServletRequest request) {
        try {
            AccountDTO accountDTO = getAccount(request);
            if (accountDTO == null) return accountNotFound();
            if (accountDTO.getRole().toString().equals("ADMIN")) {
                return ResponseEntity.ok().body(
                        seasonFacade.createSeason(seasonDTO)
                );
            } else return notOwner();
        } catch (Exception e) {
            return serverError(e);
        }
    }

    @GetMapping("/get")
    public ResponseEntity<ResponseObject<Season>> getSeasonById(@RequestBody SeasonDTO seasonDTO) {
        try {
            return ResponseEntity.ok().body(
                    seasonFacade.getSeasonById(seasonDTO)
            );
        } catch (Exception e) {
            return serverError(e);
        }
    }
    @GetMapping("/all")
    public ResponseEntity<ResponseObject<List<Season>>> getAllSeasons() {
        try {
            return ResponseEntity.ok().body(
                    seasonFacade.getAllSeasons()
            );
        } catch (Exception e) {
            log.error(e.getMessage());
            return serverErrors();
        }
    }
    @GetMapping("/byYear")
    public ResponseEntity<ResponseObject<List<Season>>> getSeasonsByYear(@RequestBody SeasonDTO seasonDTO) {
        try {
            return ResponseEntity.ok().body(
                    seasonFacade.getAllSeasonsByYear(seasonDTO)
            );
        } catch (Exception e) {
            log.error(e.getMessage());
            return serverErrors();
        }
    }
    @GetMapping("/delete")
    public ResponseEntity<ResponseObject<Boolean>> deleteSeasonById(@RequestBody SeasonDTO seasonDTO,
                                                                    HttpServletRequest request) {
        try {
            AccountDTO accountDTO = getAccount(request);
            if (accountDTO == null) return ResponseEntity.badRequest().body(
                    ResponseObject.<Boolean>builder()
                            .message(NOT_FOUND_ACCOUNT)
                            .build()
            );
            if (accountDTO.getRole().toString().equals("ADMIN")) {
                return ResponseEntity.ok().body(
                        seasonFacade.deleteSeason(seasonDTO)
                );
            } else return ResponseEntity.badRequest().body(
                    ResponseObject.<Boolean>builder()
                            .message(NOT_OWNER)
                            .build()
            );
        } catch (Exception e) {
            log.error(e.getMessage());
            return ResponseEntity.badRequest().body(
                    ResponseObject.<Boolean>builder()
                            .message(SERVER_ERROR)
                            .build()
            );
        }
    }


}
