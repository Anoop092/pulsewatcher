package com.github.anoop92.pulsewatch.auth.repository;

import com.github.anoop92.pulsewatch.auth.dto.RegisterRequest;
import com.github.anoop92.pulsewatch.auth.dto.RegisterResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public class UserRepository {
   final JdbcTemplate jdbcTemplate;
   @Autowired
   public UserRepository(JdbcTemplate jdbcTemplate){
       this.jdbcTemplate = jdbcTemplate;
   }
   public boolean userExists(String email){
       String sql = """
               SELECT COUNT(*) FROM users WHERE email = ?
               """;
        Integer count = jdbcTemplate.queryForObject(sql,Integer.class,email);
        return  count != null && count > 0;
   }
   public RegisterResponse save(RegisterRequest request){
       String sql = """
               INSERT INTO users(name,email,password)
               VALUES (?,?,?)
               RETURNING id
               """;
       UUID id = jdbcTemplate.queryForObject(sql,UUID.class,request.getName(),
               request.getEmail(),request.getPassword());
       return  new RegisterResponse(id, request.getName(), request.getEmail());
   }
}
