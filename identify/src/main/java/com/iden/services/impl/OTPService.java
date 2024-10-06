package com.iden.services.impl;

import com.iden.models.OTP;
import com.iden.repositories.IOTPRepository;
import com.iden.services.IOTPService;
import com.iden.utils.otp.GenerateOTPCode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.Optional;

import static com.iden.repositories.IOTPRepository.Specs.*;

@Service
@Primary
public class OTPService implements IOTPService {
    @Autowired
    private IOTPRepository otpRepository;


    @Override
    public Optional<OTP> getOTPByOTPCode(String otpCode) {
        return otpRepository.findOne(byOTPCode(otpCode));
    }

    /**
     * Tai 1 thoi diem nhat dinh chi cho phep toi da 1 ma OTP cung xuat hien tren 1 tai khoan, ma OTP co thoi gian ton tai 2p
     */
    @Override
    public String getOTPService(int accountid) {
        Optional<OTP> otp = otpRepository.findOne(byAccountId(accountid));
        if (otp.isPresent()) {
            return otp.get().getOtp();
        } else {
            return GenerateOTPCode.getOTPCode();
        }
    }

    @Override
    @Scheduled(fixedRate = 120000) //xoa ke tu luc goi ham sau 2 phut
    public void deleteOTPOutOfDate(int accountid) {
        String otp = getOTPService(accountid);
        if (otp != null) {
            otpRepository.delete(byAccountId(accountid));
        }
    }


}
