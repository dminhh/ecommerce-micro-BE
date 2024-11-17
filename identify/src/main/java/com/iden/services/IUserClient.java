package com.iden.services;

import com.iden.DTO.UserClientResponseDTO;
import com.iden.configs.FeignConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(name = "userClient", url = "http://localhost:6066", configuration = FeignConfig.class)
public interface IUserClient {
    @GetMapping("/api/info/user/info")
    ResponseEntity<UserClientResponseDTO> getUserInfo(@RequestHeader("Authorization") String token);
}
