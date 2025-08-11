package org.tronsof.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.tronsof.Entity.User;
import org.tronsof.Repository.UserRepository;


@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public ResponseEntity<?> userLogin(User user){
        User userName=userRepository.findByUserName(user.getUserName());
        User password=userRepository.findByPassword(user.getPassword());
        User role=userRepository.findByRole(user.getRole());

        if (user.getUserName().equalsIgnoreCase((userName.getUserName())) && (user.getPassword().equalsIgnoreCase((password.getPassword()))) && (user.getRole().equalsIgnoreCase((role.getRole())))){
            return new ResponseEntity<>("Login Successful", HttpStatus.OK);
        }
        return new ResponseEntity<>("Invalid Login Credentials", HttpStatus.BAD_REQUEST);
    }
}
