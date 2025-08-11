package org.tronsof.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.tronsof.Entity.OffersCoupans;
import org.tronsof.Repository.OfferCoupansRepository;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class OfferCoupansService {

    @Autowired
    private OfferCoupansRepository offerCoupansRepository;

    @Value("${image.upload.folder}")
    String folderPath;

    public OffersCoupans addOffers(String coupanCode, int percentage, String description, LocalDateTime expiryDate, String status, MultipartFile offerImage) {
        try {
            OffersCoupans offers = new OffersCoupans();
            if (!offerImage.isEmpty()) {
                long timeMillis = System.currentTimeMillis();
                String targetPath = folderPath + timeMillis + ".jpg";

                Files.copy(offerImage.getInputStream(), Paths.get(targetPath), StandardCopyOption.REPLACE_EXISTING);
                offers.setOfferImage(timeMillis + ".jpg");

            } else {
                offers.setOfferImage(null);
            }
            offers.setCoupanCode(coupanCode);
            offers.setPercentage(percentage);
            offers.setDescription(description);
            offers.setExpiryDate(expiryDate);
            boolean result = (status.equalsIgnoreCase("Active")) ? true:false;
            offers.setStatus(result);
            return offerCoupansRepository.save(offers);
        } catch (Exception e) {
            System.out.println(e);
        }
        return null;
    }

    public List<OffersCoupans> getAllOffers(){
        return offerCoupansRepository.findAll();
    }
}
