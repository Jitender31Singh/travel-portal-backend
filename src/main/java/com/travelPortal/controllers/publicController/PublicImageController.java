package com.travelPortal.controllers.publicController;

import com.travelPortal.entities.PackageImage;
import com.travelPortal.services.service.PackageImageService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/public/images")
@RequiredArgsConstructor
public class PublicImageController {

    private final PackageImageService service;

    @GetMapping
    public List<PackageImage> getImages(
            @RequestParam("parentId") String parentId,
            @RequestParam("type") Integer type) {

        return service.getImages(parentId, type);
    }
}
