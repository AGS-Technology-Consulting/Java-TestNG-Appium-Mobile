package com.mobile.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoggerUtil {
    private static final Logger logger = LogManager.getLogger(LoggerUtil.class);
    
    public static void info(String message) {
        logger.info(message);
    }
    
    public static void debug(String message) {
        logger.debug(message);
    }
    
    public static void error(String message) {
        logger.error(message);
    }
    
    public static void warn(String message) {
        logger.warn(message);
    }
    
    public static void testStart(String testName) {
        logger.info("═══════════════════════════════════════════════════════════");
        logger.info("🧪 TEST START: " + testName);
        logger.info("═══════════════════════════════════════════════════════════");
    }
    
    public static void testEnd(String testName, String status) {
        String emoji = status.equals("PASSED") ? "✅" : "❌";
        logger.info("───────────────────────────────────────────────────────────");
        logger.info(emoji + " TEST " + status + ": " + testName);
        logger.info("═══════════════════════════════════════════════════════════");
        logger.info("");
    }
    
    public static void step(String stepDescription) {
        logger.info("   ▶ " + stepDescription);
    }
    
    public static void verify(String verification) {
        logger.info("   ✓ " + verification);
    }
}
