package com.formation.produits.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.formation.produits.entities.Image;

public interface ImageRepository extends JpaRepository<Image, Long>{

}
