package com.blogApplication.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.blogApplication.Entites.User;

public interface UserRepo extends JpaRepository<User,Integer>{

}
