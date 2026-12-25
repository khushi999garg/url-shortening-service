package com.urlshortener.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.urlshortener.entity.Url;

@Repository
public interface UrlRepository extends JpaRepository<Url, Long>{

    public boolean existsByShortCode(String shortCode);
}
