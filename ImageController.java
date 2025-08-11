package org.tronsof.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.tronsof.Service.ImageService;

import java.io.IOException;

@RestController
@RequestMapping("/api")
public class ImageController {
    @Autowired
    private ImageService imgserv;

    @GetMapping("/image/{imageName}")
    public ResponseEntity<?> getImage(@PathVariable String imageName) throws IOException {
        return imgserv.serveImage(imageName);
    }
}
