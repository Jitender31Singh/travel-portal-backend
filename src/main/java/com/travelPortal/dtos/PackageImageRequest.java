package com.travelPortal.dtos;

import lombok.Data;

@Data
public class PackageImageRequest {

    private String parentId;

    private Integer referenceType;

    private String imageUrl;

    private Integer displayOrder;

    private Boolean coverImage;
}