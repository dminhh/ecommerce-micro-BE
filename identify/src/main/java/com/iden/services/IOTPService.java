package com.iden.services;

import com.iden.models.OTP;
import org.springframework.stereotype.Service;

import java.util.Optional;


@Service
public interface IOTPService {
    Optional<OTP> getOTPByOTPCode(String otpCode);
    String getOTPService(int accountid);
    void deleteOTPOutOfDate(int accountid);
}
