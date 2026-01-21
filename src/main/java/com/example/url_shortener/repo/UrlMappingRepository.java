package com.example.url_shortener.repo;

import com.example.url_shortener.entity.UrlMapping;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UrlMappingRepository extends JpaRepository <UrlMapping, Long>{
    UrlMapping findByShortCode(String shortCode);
}
