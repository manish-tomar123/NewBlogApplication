package com.blogApplication.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.blogApplication.Entites.Categories;

public interface CategoryRepo extends JpaRepository<Categories, Integer> {}
