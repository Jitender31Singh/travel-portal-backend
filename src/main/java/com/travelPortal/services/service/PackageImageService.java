package com.travelPortal.services.service;

import com.travelPortal.entities.PackageImage;

import java.util.List;

public interface PackageImageService {

    PackageImage save(
            PackageImage image
    );

    List<PackageImage> getImages(

            String parentId,

            Integer type
    );

    void delete(String id);
}