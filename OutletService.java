package org.tronsof.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.tronsof.Entity.Outlets;
import org.tronsof.Repository.OutletRepository;

import java.util.List;

@Service
public class OutletService {

    @Autowired
    private OutletRepository outletRepository;

    public Outlets addNewOutlet(String location, String pinCode){
        Outlets outlets=new Outlets();
        outlets.setLocation(location);
        outlets.setPinCode(pinCode);
        return outletRepository.save(outlets);
    }

    public List<Outlets> allOutlets(){
        return outletRepository.findAll();
    }
}
