package com.travelPortal.controllers.adminController;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/admin/images")
public class ImageController {

    @Value("${file.upload.directory}")
    private String uploadDir;

    @PostMapping(
            value="/upload",
            consumes =
                    MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public Map<String,String> upload(

            @RequestParam("image")
            MultipartFile image,

            @RequestParam("slug")
            String slug)

            throws IOException {

        slug = slug
                .toLowerCase()
                .replaceAll(
                        "[^a-z0-9-]",
                        ""
                );

        String extension =

                image
                        .getOriginalFilename()

                        .substring(

                                image
                                        .getOriginalFilename()
                                        .lastIndexOf(".")
                        );

        String fileName =

                slug
                        + "_"
                        + UUID.randomUUID()
                        + extension;

        Path uploadPath =

                Paths.get(
                        uploadDir,
                        fileName
                );

        Files.createDirectories(
                uploadPath.getParent()
        );

        Files.copy(

                image.getInputStream(),

                uploadPath,

                StandardCopyOption.REPLACE_EXISTING
        );

        return Map.of(

                "imageUrl",

                "/uploads/images/"
                        + fileName
        );
    }
}