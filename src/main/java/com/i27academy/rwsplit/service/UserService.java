package com.i27academy.rwsplit.service;

import com.i27academy.rwsplit.entity.User;
import com.i27academy.rwsplit.repository.UserRepository;
import com.i27academy.rwsplit.config.DataSourceContextHolder;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    public void createUser(String name) {
        DataSourceContextHolder.setWrite();
        try {
            repo.save(new User(name));
        } finally {
            DataSourceContextHolder.clear();
        }
    }

    public List<User> getAllUsers() {
        DataSourceContextHolder.setRead();
        try {
            return repo.findAll();
        } finally {
            DataSourceContextHolder.clear();
        }
    }
}
