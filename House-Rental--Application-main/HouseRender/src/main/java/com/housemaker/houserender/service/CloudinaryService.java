// File: src/main/java/com/housemaker/houserender/service/CloudinaryService.java
package com.housemaker.houserender.service;

import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;

public interface CloudinaryService {
    /**
     * Uploads a file to Cloudinary.
     *
     * @param file the file to upload
     * @return the public URL of the uploaded file
     * @throws IOException if an I/O error occurs
     */
    String uploadFile(MultipartFile file) throws IOException;
}