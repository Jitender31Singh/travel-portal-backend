package com.travelPortal.services.service;

import com.travelPortal.entities.FAQ;

import java.util.List;

public interface FAQService {

    FAQ save(
            FAQ faq
    );

    FAQ update(
            String id,
            FAQ faq
    );

    List<FAQ> getFaqs(

            String referenceId,

            Integer type
    );

    void delete(
            String id
    );
}