package com.example.busbooking.repository;
import com.example.busbooking.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
public interface UserRepository extends JpaRepository<User,Long>{}