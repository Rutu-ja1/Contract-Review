package com.rutuja.contract_review.service;

import java.util.*;

public class ClauseService {

    public static List<Map<String, String>> detectClauses(String text) {

        List<Map<String, String>> results = new ArrayList<>();
        text = text.toLowerCase();

        checkClause(text, results, "Liability",
                new String[]{"liability","damages","indemnify"});

        checkClause(text, results, "Payment",
                new String[]{"payment","fees","invoice"});

        checkClause(text, results, "Termination",
                new String[]{"terminate","termination","notice"});

        checkClause(text, results, "Confidentiality",
                new String[]{"confidential","nda","non-disclosure"});

        return results;
    }

    private static void checkClause(String text,
                                    List<Map<String, String>> results,
                                    String clauseType,
                                    String[] keywords) {

        for(String word : keywords){
            if(text.contains(word)){
                Map<String,String> map = new HashMap<>();
                map.put("clause", clauseType);
                map.put("keywordFound", word);
                results.add(map);
                break;
            }
        }
    }
}
