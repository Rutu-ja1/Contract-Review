package com.rutuja.contract_review.util;

import org.apache.tika.Tika;
import org.springframework.web.multipart.MultipartFile;

public class TextExtractor {

    public static String extractText(MultipartFile file) {
        try {
            Tika tika = new Tika();
            return tika.parseToString(file.getInputStream());
        } catch (Exception e) {
            throw new RuntimeException("Failed to extract text");
        }
    }
}
