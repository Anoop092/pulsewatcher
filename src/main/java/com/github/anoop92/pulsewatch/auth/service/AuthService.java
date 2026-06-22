package com.github.anoop92.pulsewatch.auth.service;

import com.github.anoop92.pulsewatch.auth.dto.RegisterRequest;
import com.github.anoop92.pulsewatch.auth.dto.RegisterResponse;
import com.github.anoop92.pulsewatch.auth.repository.UserRepository;
import com.github.anoop92.pulsewatch.error.UserAlreadyExistsException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    PasswordEncoder encoder;
    UserRepository repository;
    @Autowired
    public AuthService(PasswordEncoder encoder, UserRepository repository){
        this.encoder = encoder;
        this.repository = repository;
    }
    public RegisterResponse register(RegisterRequest request){
        String name = request.getName();
        String email = request.getEmail();
        // check email exist or not
        if(repository.userExists(email)) throw new UserAlreadyExistsException("email already exists");
        String encodedPassword = encoder.encode(request.getPassword());
        RegisterRequest registerRequest = new RegisterRequest(name,email,encodedPassword);
        // register user in database
        RegisterResponse response = repository.save(registerRequest);
        return response;
    }
}
