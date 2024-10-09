package com.iden.services;

import com.iden.models.OTP;
import org.springframework.stereotype.Service;

import java.util.Optional;


@Service
public interface IOTPService {
    Optional<OTP> getOTPByOTPCode(String otpCode);
    Optional<OTP> getOTPByAccountId(int accountid);
    void deleteOTPByAccountId(int accountid);
    void deleteOTPByOTPCode(String otpCode);

}
