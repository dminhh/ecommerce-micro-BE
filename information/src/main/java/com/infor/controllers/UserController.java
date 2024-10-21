package com.infor.controllers;

import com.common.DTO.ApiResponse;
import com.common.utils.ConvertJson;
import com.iden.services.IJwtTokenService;
import com.infor.models.User;
import com.infor.services.IUserService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/user")
public class UserController {
    @Autowired
    private IUserService userService;
    @Autowired
    private IJwtTokenService jwtTokenService;
    @Autowired
    private ConvertJson convertJson;
    @Autowired
    private RedisTemplate<String, String> redisTemplate;
    @RequestMapping("/info")
    public ResponseEntity<ApiResponse<User>> getUserInfo(HttpServletRequest request) {
        String JWT = jwtTokenService.getUsernameByRequest(request);

    }
}
