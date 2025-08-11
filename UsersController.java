package org.tronsof.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.tronsof.Entity.Users;
import org.tronsof.Service.UsersService;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:5173/")
public class UsersController {

    @Autowired
    private UsersService usersService;

    @PostMapping("/addusers")
    public ResponseEntity<Users> addUsers(@RequestParam String role, @RequestParam String userFullName, @RequestParam String mobileNumber,
                                          @RequestParam String email,
                                          @RequestParam String flatNo,
                                          @RequestParam String buildingName,
                                          @RequestParam String streetName,
                                          @RequestParam String landmark,
                                          @RequestParam String pincode,
                                          @RequestParam String adharNumber,
                                          @RequestParam MultipartFile adharImage,
                                          @RequestParam MultipartFile userImage,
                                          @RequestParam String status){
        Users users = usersService.addUsers(role, userFullName, mobileNumber, email, flatNo, buildingName, streetName, landmark, pincode, adharNumber, adharImage, userImage, status);
        return ResponseEntity.status(201).body(users);
    }

    @GetMapping("/allcustomers")
    public ResponseEntity<List<Users>> getAllCustomers(){
        List<Users> customers=usersService.getAllCustomers();
        return ResponseEntity.status(200).body(customers);
    }

    @GetMapping("/alldeliveryboys")
    public ResponseEntity<List<Users>> getAllDeliveryBoys(){
        List<Users> deliveryBoys=usersService.getAllDeliveryBoys();
        return ResponseEntity.status(200).body(deliveryBoys);
    }
}
