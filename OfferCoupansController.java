package org.tronsof.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.tronsof.Entity.OffersCoupans;
import org.tronsof.Service.OfferCoupansService;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/offers")
@CrossOrigin(origins = "http://localhost:5173/")
public class OfferCoupansController {

    @Autowired
    private OfferCoupansService offerCoupansService;

    @PostMapping("/addoffers")
    public ResponseEntity<?> addOffersCoupans(@RequestParam String coupanCode,@RequestParam int percentage,@RequestParam String description,@RequestParam LocalDateTime expiryDate,@RequestParam String status,@RequestParam MultipartFile offerImage){
       OffersCoupans save = offerCoupansService.addOffers(coupanCode,percentage,description,expiryDate,status,offerImage);
       return ResponseEntity.status(200).body(save);
    }

    @GetMapping("alloffers")
    public ResponseEntity<?> allOffers(){
        List<OffersCoupans> offersList = offerCoupansService.getAllOffers();
        return ResponseEntity.status(200).body(offersList);
    }
}
