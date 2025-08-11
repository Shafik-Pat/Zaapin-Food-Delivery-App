package org.tronsof.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.tronsof.Entity.Product;
import org.tronsof.Entity.Users;
import org.tronsof.Repository.UsersRepository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;

@Service
public class UsersService {

    @Value("${image.upload.folder}")
    String folderPath;
    @Autowired
    private UsersRepository usersRepository;
    
    public Users addUsers(String role,String userFullName,String mobileNumber,
     String email,
     String flatNo,
     String buildingName,
     String streetName,
     String landmark,
     String pincode,
     String adharNumber,
     MultipartFile adharImage,
     MultipartFile userImage,
     String status
    ) {
        try {
            Users users = new Users();
            if (!adharImage.isEmpty()) {
                long timeMillis = System.currentTimeMillis();
                String targetPath = folderPath + timeMillis + ".jpg";

                Files.copy(adharImage.getInputStream(), Paths.get(targetPath), StandardCopyOption.REPLACE_EXISTING);
                users.setAdharImage(timeMillis + ".jpg");
            } else {
                users.setAdharImage(null);
            }
            if (!userImage.isEmpty()) {
                long timeMillis = System.currentTimeMillis();
                String targetPath = folderPath + timeMillis + ".jpg";

                Files.copy(userImage.getInputStream(), Paths.get(targetPath), StandardCopyOption.REPLACE_EXISTING);
                users.setUserImage(timeMillis + ".jpg");
            } else {
                users.setUserImage(null);
            }
            
            users.setRole(role);
            users.setUserFullName(userFullName);
            users.setMobileNumber(mobileNumber);
            users.setEmail(email);
            users.setFlatNo(flatNo);
            users.setBuildingName(buildingName);
            users.setStreetName(streetName);
            users.setLandmark(landmark);
            users.setPincode(pincode);
            users.setAdharNumber(adharNumber);
            users.setStatus(status);
            return usersRepository.save(users);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Users> getAllCustomers(){
        List<Users> customerList=usersRepository.findByRole("Customer");
        return customerList;
    }

    public List<Users> getAllDeliveryBoys(){
        List<Users> deliveryBoysList=usersRepository.findByRole("Delivery Boy");
        return deliveryBoysList;
    }
}
