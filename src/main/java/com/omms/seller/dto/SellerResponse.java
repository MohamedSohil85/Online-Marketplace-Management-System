package com.omms.seller.dto;

import com.omms.seller.entity.SellerApprovalStatus;

import java.time.LocalDateTime;

public record SellerResponse(

        String id,
        String companyName,
        String legalName,
        String website,
        SellerApprovalStatus approvalStatus,
        boolean stripeOnboardingComplete,
        LocalDateTime createdAt
) {
}
