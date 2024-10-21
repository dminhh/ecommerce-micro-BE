package com.infor.models;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "citys")
public class City {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;
    private String name;
    private String address_id;
}
