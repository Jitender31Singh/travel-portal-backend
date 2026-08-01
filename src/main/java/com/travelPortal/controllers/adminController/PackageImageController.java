package com.travelPortal.controllers.adminController;

import com.travelPortal.dtos.PackageImageRequest;
import com.travelPortal.entities.PackageImage;
import com.travelPortal.enums.ReferenceType;
import com.travelPortal.services.service.PackageImageService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/images")
@RequiredArgsConstructor
public class PackageImageController {

    private final PackageImageService service;

    @PostMapping("/save")
    public ResponseEntity<?> save(

            @RequestBody
            PackageImageRequest request){

        PackageImage image =

                PackageImage.builder()

                        .parentId(
                                request.getParentId())

                        .referenceType(

                                ReferenceType.fromValue(

                                        request.getReferenceType()
                                )
                        )

                        .imageUrl(
                                request.getImageUrl())

                        .displayOrder(
                                request.getDisplayOrder())

                        .coverImage(
                                request.getCoverImage())

                        .build();

        return ResponseEntity.ok(

                service.save(
                        image
                )
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable String id) {
        service.delete(id);
        return ResponseEntity.ok().build();
    }

}