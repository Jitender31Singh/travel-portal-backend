package com.travelPortal.services.serviceImpl;

import com.travelPortal.entities.FAQ;
import com.travelPortal.enums.ReferenceType;
import com.travelPortal.exceptions.ResourceNotFoundException;
import com.travelPortal.repos.FAQRepo;
import com.travelPortal.services.service.FAQService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FAQServiceImpl
        implements FAQService {

    private final FAQRepo repository;

    @Override
    public FAQ save(
            FAQ faq) {

        if(faq.getActive()==null){

            faq.setActive(
                    true
            );
        }

        return repository.save(
                faq
        );
    }

    @Override
    public FAQ update(
            String id,
            FAQ faq) {

        FAQ old = repository
                .findById(id)
                .orElseThrow(
                        () -> new ResourceNotFoundException(
                                "FAQ not found"
                        )
                );

        old.setReferenceId(faq.getReferenceId());
        old.setReferenceType(faq.getReferenceType());
        old.setQuestion(faq.getQuestion());
        old.setAnswer(faq.getAnswer());
        old.setDisplayOrder(faq.getDisplayOrder());
        if (faq.getActive() != null) {
            old.setActive(faq.getActive());
        }

        return repository.save(old);
    }

    @Override
    public List<FAQ> getFaqs(

            String referenceId,

            Integer type) {

        return repository

                .findByReferenceIdAndReferenceTypeAndActiveTrueOrderByDisplayOrderAsc(

                        referenceId,

                        ReferenceType.fromValue(
                                type
                        )
                );
    }

    @Override
    public void delete(
            String id) {

        repository.deleteById(
                id
        );
    }
}