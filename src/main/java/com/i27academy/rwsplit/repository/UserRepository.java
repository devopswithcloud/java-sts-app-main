package com.i27academy.rwsplit.repository;

import com.i27academy.rwsplit.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Integer> {
}
