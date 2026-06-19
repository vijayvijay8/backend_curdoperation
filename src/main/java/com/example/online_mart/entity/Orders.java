package com.example.online_mart.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "Orders")
@Data
public class Orders {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String order_status;

    private String payment_status;

    private String address;

    private int daytoRecive;
}
