package com.rutuja.contract_review.service;

public class RiskService {

    public static String detectRisk(String text) {

        text = text.toLowerCase();

        // HIGH RISK
        if (text.contains("unlimited liability") ||
                text.contains("no limitation of liability")) {
            return "HIGH";
        }

        // MEDIUM RISK
        if (text.contains("no refund") ||
                text.contains("non-cancellable")) {
            return "MEDIUM";
        }

        // Default
        return "LOW";
    }
}
