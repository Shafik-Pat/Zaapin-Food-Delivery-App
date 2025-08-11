package org.tronsof.config;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.File;

@Component
public class FolderSync {
    @Value("${image.upload.folder}")
    String folderPath;

    @PostConstruct
    public void init() {
        // Specify the folder path you want to create
        File directory = new File(folderPath);

        // Create the folder if it doesn't exist
        if (!directory.exists()) {
            boolean created = directory.mkdirs(); // This creates the folder along with any missing parent directories
            if (created) {
                System.out.println("Folder created successfully on startup.");
            } else {
                System.out.println("Folder creation failed.");
            }
        } else {
            System.out.println("Folder already exists.");
        }
    }
}
