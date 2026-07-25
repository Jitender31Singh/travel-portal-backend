package com.travelPortal.controllers.adminController;

import com.travelPortal.dtos.FAQRequest;
import com.travelPortal.entities.FAQ;
import com.travelPortal.enums.ReferenceType;
import com.travelPortal.services.service.FAQService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/faqs")
@RequiredArgsConstructor
public class AdminFAQController {

    private final FAQService service;

    @PostMapping
    public ResponseEntity<?> save(

            @RequestBody
            FAQRequest request){

        FAQ faq = FAQ.builder()

                .referenceId(
                        request.getReferenceId())

                .referenceType(

                        ReferenceType.fromValue(

                                request.getReferenceType()
                        )
                )

                .question(
                        request.getQuestion())

                .answer(
                        request.getAnswer())

                .displayOrder(
                        request.getDisplayOrder())

                .active(
                        request.getActive())

                .build();

        return ResponseEntity.ok(

                service.save(
                        faq
                )
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable String id,
            @RequestBody FAQRequest request){

        FAQ faq = FAQ.builder()
                .referenceId(request.getReferenceId())
                .referenceType(request.getReferenceType() != null ? ReferenceType.fromValue(request.getReferenceType()) : null)
                .question(request.getQuestion())
                .answer(request.getAnswer())
                .displayOrder(request.getDisplayOrder())
                .active(request.getActive())
                .build();

        return ResponseEntity.ok(
                service.update(
                        id,
                        faq
                )
        );
    }

    @DeleteMapping("/{id}")
    public void delete(

            @PathVariable
            String id){

        service.delete(
                id
        );
    }
}
