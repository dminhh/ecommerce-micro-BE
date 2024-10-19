package com.iden.controllers;

import com.common.utils.ApiResponseUtil;
import com.iden.DTO.ChangeInputDTO;
import com.iden.DTO.DataOutput;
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
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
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

    @Autowired
    private PasswordEncoder passwordEncoder;

    /**
     * Chuc nang dang nhap
     * Khi tai khoan cua nguoi dung da xac thuc moi co the dang nhap he thong
     */
    @PostMapping("/login")
    public  ResponseEntity<Object> login(@Valid @RequestBody LoginInputDTO inputDTO) {
        try {
            log.info("login da vao");
            DataOutput<Object> dataOutput = DataOutput.builder().build();
            Optional<Account> account = accountService.getAccountByUsername(inputDTO.getUsername());
//check pass
//            PasswordEncoder passwordEncoder  = new BCryptPasswordEncoder(10);
            if (account.isPresent() && passwordEncoder.matches(inputDTO.getPassword(),account.get().getPassword())) {
                String JWT = jwtTokenService.generateToken(account.get());
                log.info("Got JWT : {}", JWT);
                dataOutput.setSuccess(true).setData(JWT).setMessage("Dang nhap thanh cong");
                return ApiResponseUtil.ok(JWT);
//                        ResponseEntity.ok(dataOutput);
            } else {
                dataOutput.setMessage("Dang nhap khong thanh cong");
                return ApiResponseUtil.invalidated(null,"Dang nhap khong thanh cong");
//                        ResponseEntity.badRequest().body(dataOutput);
            }
        } catch (Exception e) {
            log.error(e.getMessage());
            return ApiResponseUtil.error("Lỗi server");
//                    ResponseEntity.badRequest().body(
//                    DataOutput.builder()
//                            .message("Gap loi server, kiem tra log")
//                            .build()
//            );
        }
    }

    /**
     * Chuc nang dang nhap su dung email va otp
     * Su dung email de nhan ma OTP
     */
    @PostMapping("/login/request")
    public ResponseEntity<DataOutput<Object>> loginOTPRequest(@Valid @RequestHeader String email) {
        try {
            DataOutput<Object> dataOutput = DataOutput.builder().build();
            Optional<Account> account = accountService.getAccountByEmail(email);
            if (account.isPresent()) {
                Optional<OTP> otp = otpService.getOTPByAccountId(account.get().getId());
                if (otp.isPresent()) {
                    String OTP = otp.get().getOtp();
                    emailService.sendEmail(ecommerceEmail, email, email, OTP);
                    log.info("Got OTP : {}", otp.get().getOtp());
                    dataOutput.setSuccess(true).setData(null).setMessage("Kiem tra email cua ban");
                    return ResponseEntity.ok().body(dataOutput);
                } else {
                    dataOutput.setMessage("Dang nhap khong thanh cong");
                    return ResponseEntity.badRequest().body(dataOutput);
                }
            } else {
                dataOutput.setMessage("Khong tim thay email");
                return ResponseEntity.badRequest().body(dataOutput);
            }
        } catch (Exception e) {
            log.error(e.getMessage());
            return ResponseEntity.badRequest().body(
                    DataOutput.builder()
                            .message("Gap loi server, kiem tra log")
                            .build()
            );
        }
    }

    /**
     * Chuc nang xac nhan dang nhap su dung email va otp
     * Xac thuc Email va ma OTP
     */
    @PostMapping("/login/response")
    public ResponseEntity<DataOutput<Object>> loginOTPResponse(@Valid @RequestHeader String OTPRequest, String email) {
        try {
            DataOutput<Object> dataOutput = DataOutput.builder().build();
            Optional<Account> account = accountService.getAccountByEmail(email);
            if (account.isPresent()) {
                Optional<OTP> OTP = otpService.getOTPByOTPCode(OTPRequest);
                if (OTP.isPresent()) {
                    //xoa otp sau khi da su dung
                    otpService.deleteOTPByOTPCode(OTP.get().getOtp());
                    String JWT = jwtTokenService.generateToken(account.get());
                    log.info("Got JWT : {}", JWT);
                    dataOutput.setSuccess(true).setData(JWT).setMessage("Dang nhap thanh cong");
                    return ResponseEntity.ok().body(dataOutput);
                } else {
                    dataOutput.setMessage("Dang nhap khong thanh cong");
                    return ResponseEntity.badRequest().body(dataOutput);
                }
            } else {
                dataOutput.setMessage("Khong tim thay email");
                return ResponseEntity.badRequest().body(dataOutput);
            }
        } catch (Exception e) {
            log.error(e.getMessage());
            return ResponseEntity.badRequest().body(
                    DataOutput.builder()
                            .message("Gap loi server, kiem tra log")
                            .build()
            );
        }
    }

    /**
     * Chuc nang dang ky nguoi dung
     */
    @PostMapping("/registry")
    public ResponseEntity<DataOutput<Object>> registry(@Valid @RequestBody RegistryInputDTO inputDTO) {
        log.info("register");
        try {
//            PasswordEncoder passwordEncoder  = new BCryptPasswordEncoder(10);
            DataOutput<Object> dataOutput = DataOutput.builder().build();
            if (accountService.checkIfUsernameExists(inputDTO.getUsername())) {
                dataOutput.setMessage("Username da ton tai");
                return ResponseEntity.badRequest().body(dataOutput);
            }
            if (accountService.checkIfEmailExists(inputDTO.getEmail())) {
                dataOutput.setMessage("Email da ton tai");
                return ResponseEntity.badRequest().body(dataOutput);
            }
//            if (accountService.checkIfPhoneExists(inputDTO.getPhone())) {
//                dataOutput.setMessage("So dien thoai da ton tai");
//                return ResponseEntity.badRequest().body(dataOutput);
//            }
            Role role;
            if(inputDTO.getRole()==null){
                role=Role.CUSTOMER;
            }
            else {
                role=Role.valueOf(inputDTO.getRole());
            }
            inputDTO.setPassword(passwordEncoder.encode(inputDTO.getPassword()));
            accountService.createAccount(accountMapper.registryInputToAccount(inputDTO, role));
            dataOutput.setSuccess(true)
                    .setData(null)
                    .setMessage("Tao tai khoan thanh cong");
            return ResponseEntity.ok(dataOutput);

        } catch (Exception e) {
            log.error(e.getMessage());
            return ResponseEntity.badRequest().body(
                    DataOutput.builder()
                            .message("Gap loi server, kiem tra log")
                            .build()
            );
        }
    }

    /**
     * Chuc nang quen mat khau su dung email va otp
     * Su dung email de nhan ma OTP
     */
    @GetMapping("/forgot/request")
    public ResponseEntity<DataOutput<Object>> requestForgotPassword(@Valid @RequestHeader String email) {
        try {
            DataOutput<Object> dataOutput = DataOutput.builder().build();
            Optional<Account> account = accountService.getAccountByEmail(email);
            if (account.isPresent()) {
                Optional<OTP> OTP = otpService.getOTPByAccountId(account.get().getId());
                if (OTP.isPresent()) {
                    emailService.sendEmail(ecommerceEmail, email, email, OTP.get().getOtp());
                    otpService.getOTPByAccountId(account.get().getId());
                    dataOutput.setData(null).setSuccess(true).setMessage("Kiem tra mail cua ban");
                    return ResponseEntity.ok(dataOutput);
                } else {
                    dataOutput.setMessage("Khong the tao ma OTP");
                    return ResponseEntity.badRequest().body(dataOutput);
                }
            } else {
                dataOutput.setMessage("Khong tim thay tai khoan");
                return ResponseEntity.badRequest().body(dataOutput);
            }
        } catch (Exception e) {
            log.error(e.getMessage());
            return ResponseEntity.badRequest().body(
                    DataOutput.builder()
                            .message("Gap loi server, kiem tra log")
                            .build()
            );
        }

    }

    /**
     * Xac thuc tai khoan su dung email va ma otp
     */
    @GetMapping("/forgot/response")
    public ResponseEntity<DataOutput<Object>> responseForgotPassword(@Valid @RequestHeader String email, String otp) {
        try {
            DataOutput<Object> dataOutput = DataOutput.builder().build();
            Optional<OTP> otp1 = otpService.getOTPByOTPCode(otp);
            Optional<Account> account = accountService.getAccountByEmail(email);
            if (otp1.isPresent()) {
                if (otp1.get().isInUse()) {
                    dataOutput.setMessage("Ma OTP da duoc su dung");
                    otpService.deleteOTPByAccountId(account.get().getId());
                    return ResponseEntity.badRequest().body(dataOutput);
                }
                if (account.isPresent()) {
                    String JWT = jwtTokenService.generateToken(account.get());
                    log.info("Got JWT : {}", JWT);
                    dataOutput.setSuccess(true).setData(JWT).setMessage("Lay JWT thanh cong");
                    otpService.deleteOTPByAccountId(account.get().getId());
                    return ResponseEntity.ok().body(dataOutput);
                } else {
                    dataOutput.setMessage("Khong tim thay tai khoan");
                    return ResponseEntity.badRequest().body(dataOutput);
                }
            } else {
                dataOutput.setMessage("Khong tim thay ma OTP");
                return ResponseEntity.badRequest().body(dataOutput);
            }
        } catch (Exception e) {
            log.error(e.getMessage());
            return ResponseEntity.badRequest().body(
                    DataOutput.builder()
                            .message("Gap loi server, kiem tra log")
                            .build()
            );
        }

    }

    /**
     * Thay doi tai khoan va mat khau
     * Chi co the hoat dong khi da dang nhap
     */
    @PostMapping("/change/request")
    public ResponseEntity<DataOutput<Object>> requestChangePassword(@Valid @RequestBody ChangeInputDTO changeInputDTO) {
        Optional<Account> account = accountService.getAccountByUsername(changeInputDTO.getUsername());
        DataOutput<Object> dataOutput = DataOutput.builder().build();
        try {
            if (accounts.get(account.get().getId()) != null) {
                dataOutput.setMessage("Tai khoan dang thuc hien yeu cau thay doi thong tin");
                return ResponseEntity.badRequest().body(dataOutput);
            }
            if (accountService.checkIfUsernameExists(changeInputDTO.getUsername())) {
                dataOutput.setMessage("Username da ton tai");
                return ResponseEntity.badRequest().body(dataOutput);
            }
            accounts.put(account.get().getId(), account.get());
            Optional<OTP> otp = otpService.getOTPByAccountId(account.get().getId());
            if (otp.isPresent()) {
                String email = account.get().getEmail();
                String OTP = otp.get().getOtp();
                emailService.sendEmail(ecommerceEmail, email, email, OTP);
                dataOutput.setMessage("Kiem tra email cua ban").setData(null).setSuccess(true);
                return ResponseEntity.ok().body(dataOutput);
            } else {
                dataOutput.setMessage("Loi khi tao OTP");
                return ResponseEntity.badRequest().body(dataOutput);
            }
        } catch (Exception e) {
            log.error(e.getMessage());
            return ResponseEntity.badRequest().body(
                    DataOutput.builder()
                            .message("Gap loi server, kiem tra log")
                            .build()
            );
        }
    }

    //can xoa thay doi trong vong 2 phut neu khong xac thuc otp
    @PostMapping("/change/response")
    public ResponseEntity<DataOutput<Object>> responseChangePassword(@Valid @RequestBody ChangeInputDTO changeInputDTO) {
        Optional<Account> account = accountService.getAccountByUsername(changeInputDTO.getUsername());
        DataOutput<Object> dataOutput = DataOutput.builder().build();
        try {
            if (accounts.get(account.get().getId()) != null) {
                dataOutput.setMessage("Tai khoan dang thuc hien yeu cau thay doi thong tin");
                return ResponseEntity.badRequest().body(dataOutput);
            }
            Optional<OTP> otp = otpService.getOTPByAccountId(account.get().getId());
            if (otp.isPresent()) {
                Account accountInChange = Account.builder()
                        .id(account.get().getId())
                        .username(changeInputDTO.getUsername())
                        .password(changeInputDTO.getPassword())
                        .phone(account.get().getPhone())
                        .email(account.get().getEmail())
                        .build();
                accountService.createAccount(accountInChange);
                String JWT = jwtTokenService.generateToken(accountInChange);
                dataOutput.setData(JWT).setSuccess(true).setMessage("Thay doi thanh cong");
                return ResponseEntity.ok().body(dataOutput);
            } else {
                dataOutput.setMessage("Thay doi thong tin that bai");
                return ResponseEntity.badRequest().body(dataOutput);
            }
        } catch (Exception e) {
            log.error(e.getMessage());
            return ResponseEntity.badRequest().body(
                    DataOutput.builder()
                            .message("Gap loi server, kiem tra log")
                            .build()
            );
        }
    }
}
