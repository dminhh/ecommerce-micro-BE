package com.iden.controllers;

import com.iden.DTO.ChangeInputDTO;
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

import java.util.*;

@RestController
@RequestMapping("/api/auth")
@Slf4j
public class AuthController {
    private final Map<Integer, Account> accounts = new HashMap<>();
    private final String ecommerceEmail = "montoan01102002@gmail.com";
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

    /**
     * Chuc nang dang nhap
     * Khi tai khoan cua nguoi dung da xac thuc moi co the dang nhap he thong
     */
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

    /**
     * Chuc nang dang nhap su dung email va otp
     * Su dung email de nhan ma OTP
     */
    @PostMapping("/login/request")
    public ResponseEntity<String> loginOTPRequest(@Valid @RequestBody String email) {
        try {
            Optional<Account> account = accountService.getAccountByEmail(email);
            if (account.isPresent()) {
                Optional<OTP> otp = otpService.getOTPByAccountId(account.get().getId());
                if (otp.isPresent()) {
                    emailService.sendEmail(ecommerceEmail, email, email, otp.get().getOtp());
                    log.info("Got OTP : {}", otp.get().getOtp());
                    return ResponseEntity.ok().body("Check your mail");
                } else {
                    return ResponseEntity.badRequest().body("Fail to create OTP");
                }
            } else {
                return ResponseEntity.badRequest().body("Not Found Email");
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * Chuc nang xac nhan dang nhap su dung email va otp
     * Xac thuc Email va ma OTP
     */
    @PostMapping("/login/response")
    public ResponseEntity<String> loginOTPResponse(@Valid @RequestBody String OTPRequest, String email) {
        try {
            Optional<Account> account = accountService.getAccountByEmail(email);
            if (account.isPresent()) {
                Optional<OTP> OTP = otpService.getOTPByOTPCode(OTPRequest);
                if (OTP.isPresent()) {
                    //xoa otp sau khi da su dung
                    otpService.deleteOTPByOTPCode(OTP.get().getOtp());
                    String JWT = jwtTokenService.generateToken(account.get());
                    log.info("Got JWT : {}", JWT);
                    return ResponseEntity.ok().body(JWT);
                } else {
                    return ResponseEntity.badRequest().body("Not Found OTP");
                }
            } else {
                return ResponseEntity.badRequest().body("Not Found Email");
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * Chuc nang dang ky nguoi dung
     * */
    @PostMapping("/registry")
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
            accountService.createAccount(accountMapper.registryInputToAccount(inputDTO, role));
            return ResponseEntity.ok("Account created successfully");

        } catch (Exception e) {
            log.error(e.getMessage());
            return ResponseEntity.badRequest().body("Account creation failed");
        }
    }

    /**
     * Chuc nang quen mat khau su dung email va otp
     * Su dung email de nhan ma OTP
     */
    @GetMapping("/forgot/request")
    public ResponseEntity<String> requestForgotPassword(@Valid @RequestParam String email) {
        Optional<Account> account = accountService.getAccountByEmail(email);
        if (account.isPresent()) {
            Optional<OTP> OTP = otpService.getOTPByAccountId(account.get().getId());
            if (OTP.isPresent()) {
                emailService.sendEmail(ecommerceEmail, email, email, OTP.get().getOtp());
                otpService.getOTPByAccountId(account.get().getId());
                return ResponseEntity.ok("Check your mail");
            } else {
                return ResponseEntity.badRequest().body("Fail to create OTP");
            }
        } else {
            return ResponseEntity.badRequest().body("Account not found");
        }
    }

    /**
     * Xac thuc tai khoan su dung email va ma otp
     * */
    @GetMapping("/forgot/response")
    public ResponseEntity<String> responseForgotPassword(@Valid @RequestParam String email, String otp) {
        Optional<OTP> otp1 = otpService.getOTPByOTPCode(otp);
        Optional<Account> account = accountService.getAccountByEmail(email);
        if (otp1.isPresent()) {
            if (otp1.get().isInUse()) {
                otpService.deleteOTPByAccountId(account.get().getId());
                return ResponseEntity.badRequest().body("OTP is already in use");
            }
            if (account.isPresent()) {
                String JWT = jwtTokenService.generateToken(account.get());
                log.info("Got JWT : {}", JWT);
                otpService.deleteOTPByAccountId(account.get().getId());
                return ResponseEntity.ok().body(JWT);
            } else {
                return ResponseEntity.badRequest().body("Account not found");
            }
        } else {
            return ResponseEntity.badRequest().body("OTP not found");
        }
    }

    /**
     *  Thay doi tai khoan va mat khau
     *  Chi co the hoat dong khi da dang nhap
     * */
    @PostMapping("/change/request")
    public ResponseEntity<String> requestChangePassword(@Valid @RequestBody ChangeInputDTO changeInputDTO){
        Optional<Account> account = accountService.getAccountByUsername(changeInputDTO.getUsername());
        try {
            if(accounts.get(account.get().getId()) != null) {
                return ResponseEntity.badRequest().body("Account already in-change, check your email to valid first");
            }
            if (accountService.checkIfUsernameExists(changeInputDTO.getUsername())) {
                return ResponseEntity.badRequest().body("Username already exists");
            }
            accounts.put(account.get().getId(), account.get());
            Optional<OTP> otp = otpService.getOTPByAccountId(account.get().getId());
            if(otp.isPresent()) {
                String email = account.get().getEmail();
                String OTP = otp.get().getOtp();
                emailService.sendEmail(ecommerceEmail, email, email, OTP);
                return ResponseEntity.ok().body("Check your mail");
            } else {
                return ResponseEntity.badRequest().body("Fail create OTP");
            }
        } catch (Exception e) {
            log.error(e.getMessage());
            accounts.remove(account.get().getId());
            return ResponseEntity.badRequest().body("Account change fail");
        }
    }
    //can xoa thay doi trong vong 2 phut neu khong xac thuc otp
//    @PostMapping("/change/response")
//    public ResponseEntity<String> responseChangePassword(@Valid @RequestBody ChangeInputDTO changeInputDTO){
//        Optional<Account> account = accountService.getAccountByUsername(changeInputDTO.getUsername());
//        try {
//            if(accounts.get(account.get().getId()) != null) {
//                return ResponseEntity.badRequest().body("Account already in-change, check your email to valid first");
//            }
//            if (accountService.checkIfUsernameExists(changeInputDTO.getUsername())) {
//                return ResponseEntity.badRequest().body("Username already exists");
//            }
//            accounts.put(account.get().getId(), account.get());
//            Optional<OTP> otp = otpService.getOTPByAccountId(account.get().getId());
//            if(otp.isPresent()) {
//                String email = account.get().getEmail();
//                String OTP = otp.get().getOtp();
//                emailService.sendEmail(ecommerceEmail, email, email, OTP);
//                return ResponseEntity.ok().body("Check your mail");
//            } else {
//                return ResponseEntity.badRequest().body("Fail create OTP");
//            }
//        } catch (Exception e) {
//            log.error(e.getMessage());
//            accounts.remove(account.get().getId());
//            return ResponseEntity.badRequest().body("Account change fail");
//        }
//    }
}
