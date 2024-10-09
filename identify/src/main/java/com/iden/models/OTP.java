package com.iden.models;

import com.iden.utils.otp.GenerateOTPCode;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "otp")
@Builder
public class OTP {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;
    private int accountid;
    @Builder.Default
    private String otp = GenerateOTPCode.getOTPCode();
    @Builder.Default
    private LocalDateTime created = LocalDateTime.now();
    @Builder.Default
    //gia tri in Use su dung o day co nghia la trong khoang thoi gian 2 phut,
    // OTP da duoc su dung hay chua
    private boolean inUse = false;
}
