package com.example.url_shortener.entity;


import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class UrlMapping {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String shortCode;
    private String longUrl;
}
