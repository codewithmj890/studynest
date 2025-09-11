package com.studynest.demo.util;

import org.springframework.web.util.HtmlUtils;
import java.util.regex.Pattern;

public class SecurityUtils {
    
    private static final Pattern VALID_ROLE_PATTERN = Pattern.compile("^(ADMIN|PROFESSOR|STUDENT)$");
    
    public static String sanitizeInput(String input) {
        if (input == null) return null;
        return HtmlUtils.htmlEscape(input.trim());
    }
    
    public static String sanitizeForLogging(String input) {
        if (input == null) return "null";
        return input.replaceAll("\\p{Cntrl}", "_");
    }
    
    public static boolean isValidRole(String role) {
        return role != null && VALID_ROLE_PATTERN.matcher(role.toUpperCase(java.util.Locale.ROOT)).matches();
    }
}