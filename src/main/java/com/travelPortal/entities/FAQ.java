package com.travelPortal.entities;

import com.travelPortal.enums.ReferenceType;
import lombok.Builder;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("faqs")
@Data
@Builder
public class FAQ {

    @Id
    private String id;

    private String referenceId;

    private ReferenceType referenceType;

    private String question;

    private String answer;

    private Integer displayOrder;

    private Boolean active;
}