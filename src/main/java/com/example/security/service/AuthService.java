package com.example.security.service;

import at.favre.lib.crypto.bcrypt.BCrypt;
import com.example.security.dto.ResponseWrapperDto;
import com.example.security.dto.UserDto;
import com.example.security.exception.AlreadyExistException;
import com.example.security.exception.DoesntExistException;
import com.example.security.exception.MissingInputException;
import com.example.security.exception.PasswordDoesntMatchException;
import com.example.security.model.UserModel;
import com.example.security.repository.UserRepository;
import com.example.security.utils.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final JwtUtils jwtUtils;

    public ResponseWrapperDto createUser(UserDto userDto){
        if(userDto.getEmail()==null || userDto.getEmail().trim().isEmpty()){
             throw new MissingInputException("Email field is missing");
        }
        Optional<UserModel> user=userRepository.findByEmail(userDto.getEmail());
        if(user.isPresent()){
            throw new AlreadyExistException("User with "+userDto.getEmail()+" already exist!!");
        }
        String hashedPassword= BCrypt.withDefaults().hashToString(12,userDto.getPassword().toCharArray());
        //create user
        UserModel userModel=UserModel.builder()
                .email(userDto.getEmail())
                .role(userDto.getRole())
                .username(userDto.getUsername())
                .password(hashedPassword)
                .build();

        String token=jwtUtils.GenerateJwt(userDto.getEmail());
        String email=userRepository.save(userModel).getEmail();

        return ResponseWrapperDto.builder()
                .status(HttpStatus.OK.value())
                .message("User created Sucessfully")
                .user(
                        UserDto.builder().email(email).build()
                )
                .token(token)
                .build();
    }

    public ResponseWrapperDto loginUser(UserDto userDto){
        if(userDto.getEmail()==null || userDto.getEmail().isBlank()){
            throw new MissingInputException("Email field is missing");
        }
        Optional<UserModel> user=userRepository.findByEmail(userDto.getEmail());
        if(user.isEmpty()){
            throw new DoesntExistException("User with "+userDto.getEmail()+" doesn't exist!!");
        }

        UserModel userModel=user.get();
        if(!BCrypt.verifyer().verify(
                userDto.getPassword().toCharArray(), userModel.getPassword().toCharArray()
            ).verified){
            throw new PasswordDoesntMatchException("Entered password doesn't match from db");
        }
        String token=jwtUtils.GenerateJwt(userDto.getEmail());
        return ResponseWrapperDto.builder()
                .status(HttpStatus.OK.value())
                .message("Login sucessfull")
                .user(UserDto.builder().email(userDto.getEmail()).build())
                .token(token)
                .build();
    }
}
