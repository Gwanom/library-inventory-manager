package com.gwanom.library_inventory_manager.data.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gwanom.library_inventory_manager.data.entity.BookEntity;

public interface BookRepository extends JpaRepository<BookEntity, UUID> {

    
}