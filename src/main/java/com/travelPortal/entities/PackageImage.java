package com.travelPortal.entities;

import com.travelPortal.enums.ReferenceType;
import lombok.Builder;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document("package_images")
@Data
@Builder
public class PackageImage {

    @Id
    private String id;

    private String parentId;

    private ReferenceType referenceType;

    private String imageUrl;

    private Integer displayOrder;

    private LocalDateTime createdAt;
    private Boolean coverImage;
}
