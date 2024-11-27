package com.infor.models;

import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "address")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;
    private int city_id;
    private int district_id;
    private int ward_id;
    @Lob
    @Column(columnDefinition = "TEXT")
    private String street;
    private int user_id;
    @Lob
    @Column(columnDefinition = "TEXT")
//    Nguoi nhan hang
    private String  consignee;
    @Builder.Default
    private LocalDateTime created_at = LocalDateTime.now();
    @Builder.Default
    private LocalDateTime updated_at = LocalDateTime.now();
    @Nullable
    private String phone = "";
}
