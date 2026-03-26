package org.nawaz.bookmyshowproj.service;

import lombok.AllArgsConstructor;
import org.nawaz.bookmyshowproj.DTO.UserRequest;
import org.nawaz.bookmyshowproj.entity.User;
import org.nawaz.bookmyshowproj.repository.UserRepository;
import org.springframework.stereotype.Service;

import  java.util.List;

@Service
@AllArgsConstructor //this will remove 9 code line error
public class UserService {

    private final UserRepository userRepository;

    public User register(UserRequest request)
    {
        if(userRepository.existsByEmail(request.getEmail()))
        {
            throw new RuntimeException("Email already exist" + request.getEmail());
        }

        //using builder for object initialization of any member
        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(request.getPassword())
                .phone(request.getPhoneNo())
                .build();

        //we made object of entity
        return userRepository.save(user);
    }

    public User login(UserRequest request)
    {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found with email:" + request.getEmail()));

        if(!user.getPassword().equals(request.getPassword())) {
            throw new RuntimeException("Invalid Password" + request.getPassword());
        }

        return user;
    }

    public List<User> getAllUser(UserRequest userRequest)
    {
        return  userRepository.findAll();
    }

    public User getUserById(Long id)
    {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User is not exist" + id));
    }




}
