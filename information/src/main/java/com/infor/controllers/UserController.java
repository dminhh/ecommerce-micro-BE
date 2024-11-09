package com.infor.controllers;

import com.common.DTO.ResponseObject;
import com.common.utils.ConvertJson;
import com.infor.DTO.InfoInputDTO;
import com.infor.filters.JwtTokenService;
import com.infor.models.User;
import com.infor.services.IUserService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Optional;


@Slf4j
@RestController
@RequestMapping("/api/user")
public class UserController {
    @Autowired
    private IUserService userService;
    @Autowired
    private JwtTokenService jwtTokenService;
    @Autowired
    private ConvertJson convertJson;
    @Autowired
    private RedisTemplate<String, String> redisTemplate;
//    @GetMapping("/info")
//    public ResponseEntity<ResponseObject<User>> getUserInfo(HttpServletRequest request) {
//        try {
//            String JWT = jwtTokenService.getToken(request);
//            int accountId = jwtTokenService.getAccountId(JWT);
//            Optional<User> user = userService.getUserByAccountId(accountId);
//            if(user.isPresent()) {
//                return ResponseEntity.ok().body(
//                        ResponseObject.<User>builder()
//                                .data(user.get())
//                                .isSuccess(true)
//                                .message("Lay thong tin thanh cong")
//                                .build()
//                );
//            } else return ResponseEntity.badRequest().body(
//                    ResponseObject.<User>builder()
//                            .message("Khong tim thay user")
//                            .build()
//            );
//        } catch (Exception e){
//            log.error(e.getMessage());
//            return ResponseEntity.badRequest().body(
//                    ResponseObject.<User>builder()
//                            .message("Gap loi server")
//                            .build()
//            );
//        }
//
//    }
    @PostMapping("/change/info")
    public ResponseEntity<ResponseObject<User>> changeUserInfo(
            HttpServletRequest request,
            @RequestBody InfoInputDTO input
    ) {
        try {
            String JWT = jwtTokenService.getToken(request);
            int accountId = jwtTokenService.getAccountId(JWT);
            Optional<User> user = userService.getUserByAccountId(accountId);
            if (user.isPresent()) {
                user.get().setFull_name(input.getFull_name());
                user.get().setPhone(input.getPhone());
                User user1 = userService.createUser(user.get());
                return ResponseEntity.ok().body(
                        ResponseObject.<User>builder()
                                .message("Thay doi thong tin thanh cong")
                                .isSuccess(true)
                                .data(user1)
                                .build()
                );
            } else {
                return ResponseEntity.badRequest().body(
                        ResponseObject.<User>builder()
                                .message("Khong tim thay user")
                                .build()
                );
            }
        } catch (Exception e){
            return ResponseEntity.badRequest().body(
                    ResponseObject.<User>builder()
                            .message("Gap loi server")
                            .build()
            );
        }
    }
    @GetMapping("/info")
    public ResponseEntity<ResponseObject<User>> getUserInfo(HttpServletRequest request) {
        try {
            SecurityContext context = SecurityContextHolder.getContext();
            String accountId = context.getAuthentication().getName();
            log.info("account, {}" , accountId);
            Optional<User> user = userService.getUserByAccountId(Integer.parseInt(accountId));
            if(user.isPresent()) {
                return ResponseEntity.ok().body(
                        ResponseObject.<User>builder()
                                .data(user.get())
                                .isSuccess(true)
                                .message("Lay thong tin thanh cong")
                                .build()
                );
            } else return ResponseEntity.badRequest().body(
                    ResponseObject.<User>builder()
                            .message("Khong tim thay user")
                            .build()
            );
        } catch (Exception e){
            log.error(e.getMessage());
            return ResponseEntity.badRequest().body(
                    ResponseObject.<User>builder()
                            .message("Gap loi server")
                            .build()
            );
        }

    }

    @PostMapping("/change/avt")
    public ResponseEntity<ResponseObject<User>> changeAvatarInfo(
            @RequestParam("file") MultipartFile file
    ) {
        try {
//            = file.getOriginalFilename();
//           String avtUrl =
            return null;
        } catch (Exception e){
            return ResponseEntity.badRequest().body(
                    ResponseObject.<User>builder()
                            .message("Gap loi server")
                            .build()
            );
        }
    }
}
