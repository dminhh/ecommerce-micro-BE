package com.iden.controllers;

import com.iden.DTO.LoginInputDTO;
import com.iden.DTO.RegistryInputDTO;
import com.iden.mappers.AccountMapper;
import com.iden.models.Account;
import com.iden.models.ENUM.Role;
import com.iden.services.IAccountService;
import com.iden.services.IJwtTokenService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private IJwtTokenService jwtTokenService;
    @Autowired
    private IAccountService accountService;
    @Autowired
    private AccountMapper accountMapper;
    @PostMapping("/login")
    public ResponseEntity<String> login(@Valid @RequestBody LoginInputDTO inputDTO){
        try{
            Optional<Account> account = accountService.getAccountByUsername(inputDTO.getUsername());
            if(account.isPresent()){
                return ResponseEntity.ok(jwtTokenService.generateToken(account.get()));
            } else {
                return ResponseEntity.badRequest().body("Not Found Account");
            }
        } catch (Exception e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    @PostMapping("/registry")
    public ResponseEntity<String> registry(@Valid @RequestBody RegistryInputDTO inputDTO){
        try {
            if(accountService.checkIfUsernameExists(inputDTO.getUsername())){
                return ResponseEntity.badRequest().body("Username already exists");
            }
            if(accountService.checkIfEmailExists(inputDTO.getEmail())){
                return ResponseEntity.badRequest().body("Email already exists");
            }
            if(accountService.checkIfPhoneExists(inputDTO.getPhone())){
                return ResponseEntity.badRequest().body("Phone already exists");
            }
            Role role = Role.valueOf(inputDTO.getRole());
            String username = inputDTO.getUsername();
            accountService.createAccount(accountMapper.registryInputToAccount(inputDTO, role));
            boolean b = accountService.checkIfUsernameExists(username);
            if(b){
                return ResponseEntity.ok("Account created successfully");
            } else {
                return ResponseEntity.badRequest().body("Account creation failed");
            }
        } catch (Exception e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
