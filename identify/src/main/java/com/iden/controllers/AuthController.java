package com.iden.controllers;

import com.iden.DTO.LoginInputDTO;
import com.iden.DTO.RegistryInputDTO;
import com.iden.mappers.AccountMapper;
import com.iden.models.Account;
import com.iden.models.ENUM.Role;
import com.iden.models.OTP;
import com.iden.services.IAccountService;
import com.iden.services.IEmailService;
import com.iden.services.IJwtTokenService;
import com.iden.services.IOTPService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@Slf4j
public class AuthController {
    @Autowired
    private IJwtTokenService jwtTokenService;
    @Autowired
    private IAccountService accountService;
    @Autowired
    private AccountMapper accountMapper;
    @Autowired
    private IEmailService emailService;
    @Autowired
    private IOTPService otpService;

    @PostMapping("/login")
    public ResponseEntity<String> login(@Valid @RequestBody LoginInputDTO inputDTO) {
        try {
            Optional<Account> account = accountService.getAccountByUsername(inputDTO.getUsername());
            if (account.isPresent()) {
                String JWT = jwtTokenService.generateToken(account.get());
                log.info("Got JWT : {}", JWT);
                return ResponseEntity.ok(JWT);
            } else {
                return ResponseEntity.badRequest().body("Not Found Account");
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/request/registry")
    public ResponseEntity<String> registry(@Valid @RequestBody RegistryInputDTO inputDTO) {
        try {
            if (accountService.checkIfUsernameExists(inputDTO.getUsername())) {
                return ResponseEntity.badRequest().body("Username already exists");
            }
            if (accountService.checkIfEmailExists(inputDTO.getEmail())) {
                return ResponseEntity.badRequest().body("Email already exists");
            }
            if (accountService.checkIfPhoneExists(inputDTO.getPhone())) {
                return ResponseEntity.badRequest().body("Phone already exists");
            }
            Role role = Role.valueOf(inputDTO.getRole());
            String username = inputDTO.getUsername();
            accountService.createAccount(accountMapper.registryInputToAccount(inputDTO, role));
            boolean b = accountService.checkIfUsernameExists(username);
            if (b) {
                return ResponseEntity.ok("Account created successfully");
            } else {
                return ResponseEntity.badRequest().body("Account creation failed");
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
//    @PostMapping("/response/registry")
//    public ResponseEntity<String> responseRegistry(@Valid @RequestParam String otp) {
//        try {
//
//            accountService.createAccount(accountMapper.registryInputToAccount(inputDTO, role));
//            boolean b = accountService.checkIfUsernameExists(username);
//            if (b) {
//                return ResponseEntity.ok("Account created successfully");
//            } else {
//                return ResponseEntity.badRequest().body("Account creation failed");
//            }
//        } catch (Exception e) {
//            return ResponseEntity.badRequest().body(e.getMessage());
//        }
//    }
    @GetMapping("/request/otp")
    public ResponseEntity<String> requestOtp(@Valid @RequestParam String email) {
        Optional<Account> account = accountService.getAccountByEmail(email);
        if (account.isPresent()) {
            emailService.sendEmail(email, email, "OTP", otpService.getOTPService(account.get().getId()));
            otpService.deleteOTPOutOfDate(account.get().getId());
            return ResponseEntity.ok("OTP sent");
        } else {
            return ResponseEntity.badRequest().body("Account not found");
        }
    }

    @GetMapping("/response/otp")
    public ResponseEntity<String> responseOTP(@Valid @RequestParam String otp) {
        Optional<OTP> otp1 = otpService.getOTPByOTPCode(otp);
        if (otp1.isPresent()) {
            Optional<Account> account = accountService.getAccountById(otp1.get().getAccountid());
            if (account.isPresent()) {
                emailService.sendEmail(account.get().getEmail(),
                        account.get().getEmail(),
                        "OTP",
                        otpService.getOTPService(account.get().getId()));
                otpService.deleteOTPOutOfDate(account.get().getId());
                return ResponseEntity.ok("OTP sent");
            } else {
                return ResponseEntity.badRequest().body("Account not found");
            }
        } else {
            return ResponseEntity.badRequest().body("OTP not found");
        }
    }
}
