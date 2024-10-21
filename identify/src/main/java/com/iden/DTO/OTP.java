package com.iden.DTO;

import com.iden.utils.otp.GenerateOTPCode;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Builder
public class OTP {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;
    private int accountid;
    @Builder.Default
    private String otp = GenerateOTPCode.getOTPCode();
}
