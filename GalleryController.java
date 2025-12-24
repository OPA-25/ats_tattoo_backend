package com.tattoo.ats.controller;

import com.tattoo.ats.model.Gallery;
import com.tattoo.ats.repository.GalleryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MaxUploadSizeExceededException;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Base64;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/admin/gallery")
@CrossOrigin(origins = "http://localhost:3000")
public class GalleryController {

    @Autowired
    private GalleryRepository repo;

    private final long MAX_FILE_SIZE = 10 * 1024 * 1024; // 10 MB

    // Upload image
    @PostMapping("/upload")
    public String upload(@RequestParam("image") MultipartFile file,
                         @RequestParam(value = "title", required = false) String title,
                         @RequestParam("category") String category) throws IOException {

        if (file.getSize() > MAX_FILE_SIZE) {
            throw new MaxUploadSizeExceededException(MAX_FILE_SIZE);
        }

        Gallery g = new Gallery();
        g.setTitle(title);
        g.setCategory(category);     // NEW
        g.setImage(file.getBytes());

        repo.save(g);
        return "Uploaded successfully";
    }

    // Get all images
    @GetMapping("/all")
    public List<GalleryResponse> getAll() {
        List<Gallery> list = repo.findAll();
        return list.stream().map(g -> {
            String base64Image = Base64.getEncoder().encodeToString(g.getImage());
            return new GalleryResponse(
                    g.getId(),
                    g.getTitle(),
                    g.getCategory(),   // NEW
                    base64Image
            );
        }).collect(Collectors.toList());
    }

    // DTO to send image as base64
    static class GalleryResponse {
        private int id;
        private String title;
        private String category;     // NEW
        private String base64Image;

        public GalleryResponse(int id, String title, String category, String base64Image) {
            this.id = id;
            this.title = title;
            this.category = category;
            this.base64Image = base64Image;
        }

        public int getId() { return id; }
        public String getTitle() { return title; }
        public String getCategory() { return category; }
        public String getBase64Image() { return base64Image; }
    }

    @ExceptionHandler(MaxUploadSizeExceededException.class)
    @ResponseBody
    public String handleMaxSizeException(MaxUploadSizeExceededException ex) {
        return "Error: File too large. Maximum allowed size is 10 MB.";
    }
}
