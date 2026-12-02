package com.spring.lab.testing.util;

import org.springframework.stereotype.Component;

@Component
public class LegacyTranscriptFormatter {

    private String institutionalPrefix = "APEX-LEGACY";

    private String formatInternalCode(String scholarEmail, int cohortYear) {
        if (scholarEmail == null || !scholarEmail.contains("@")) {
            return institutionalPrefix + "-" + cohortYear + "-UNKNOWN";
        }
        String handle = scholarEmail.substring(0, scholarEmail.indexOf('@')).toUpperCase();
        return institutionalPrefix + "-" + cohortYear + "-" + handle;
    }

    public String getInstitutionalPrefix() {
        return institutionalPrefix;
    }
}
