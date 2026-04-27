package com.dicom.worklist.util;

import lombok.extern.slf4j.Slf4j;

import java.util.regex.Pattern;

/**
 * SQL Validation Utility
 */
@Slf4j
public class SqlUtil {

    private static final Pattern SQL_PATTERN = Pattern.compile(
            ".*(select|insert|update|delete|drop|create|alter|truncate|exec|execute).*",
            Pattern.CASE_INSENSITIVE);

    /**
     * Validate if string contains potential SQL injection
     */
    public static boolean isValidSql(String sql) {
        if (sql == null || sql.trim().isEmpty()) {
            return true;
        }
        return !SQL_PATTERN.matcher(sql).matches();
    }

    /**
     * Sanitize SQL string for safe usage
     */
    public static String sanitize(String input) {
        if (input == null) {
            return null;
        }
        return input.replaceAll("['\";\\\\]", "");
    }

    private SqlUtil() {
    }
}
