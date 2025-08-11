package org.tronsof.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.tronsof.Entity.Outlets;
import org.tronsof.Service.OutletService;

import java.util.List;

@RestController
@RequestMapping("/api/outlet")
@CrossOrigin(origins = "http://localhost:5173/")
public class OutletController {

    @Autowired
    private OutletService outletService;

    @PostMapping("/addoutlet")
    public ResponseEntity<?> addNewOutlet(@RequestParam String location, @RequestParam String pinCode){
       Outlets save = outletService.addNewOutlet(location,pinCode);
       return ResponseEntity.status(200).body(save);
    }

    @GetMapping("/alloutlets")
    public ResponseEntity<?> allOutlets(){
        List<Outlets> outletsList = outletService.allOutlets();
        return ResponseEntity.status(200).body(outletsList);
    }
}
