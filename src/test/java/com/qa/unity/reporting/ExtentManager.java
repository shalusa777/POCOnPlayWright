package com.qa.unity.reporting;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Objects;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

/**
 * Centralized creator/holder for ExtentReports (Spark) instance.
 * - Thread-safe lazy singleton
 * - Generates timestamped HTML report under ./reports/
 * - Adds basic system info
 * - Allows light customization via system properties
 *
 * Optional system properties you can pass (e.g., via Maven -D):
 *   -Dreport.name="UI Test Results"
 *   -Dreport.title="Unity UI Automation"
 *   -Dreport.theme=DARK    // values: STANDARD or DARK
 *   -Dreport.dir=/custom/path/to/reports
 */
public final class ExtentManager {

    private static volatile ExtentReports extent;
    private static String reportPath;

    private ExtentManager() {
        // utility
    }

    /**
     * Returns a singleton ExtentReports instance.
     */
    public static ExtentReports getInstance() {
        if (extent == null) {
            synchronized (ExtentManager.class) {
                if (extent == null) {
                    extent = createInstance();
                }
            }
        }
        return extent;
    }

    /**
     * Returns the concrete path to the last created report file.
     * Example: /.../reports/ExtentReport_20260226_172130.html
     */
    public static String getReportPath() {
        return reportPath;
    }

    // ----------------------- internals -----------------------

    private static ExtentReports createInstance() {
        // Resolve report directory
        String reportsDirProp = System.getProperty("report.dir");
        Path reportsDir = (reportsDirProp == null || reportsDirProp.isBlank())
                ? Paths.get(System.getProperty("user.dir"), "reports")
                : Paths.get(reportsDirProp);

        // Ensure directory exists
        try {
            Files.createDirectories(reportsDir);
        } catch (IOException e) {
            throw new RuntimeException("Failed to create reports directory: " + reportsDir, e);
        }

        // Build timestamped report file
        String time = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        reportPath = reportsDir.resolve("ExtentReport_" + time + ".html").toString();

        // Configure Spark reporter
        ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);

        // Allow overriding the display settings via -D system properties
        String reportName = getOrDefault(System.getProperty("report.name"), "UI Test Results");
        String docTitle   = getOrDefault(System.getProperty("report.title"), "Unity UI Automation");
        String themeProp  = getOrDefault(System.getProperty("report.theme"), "STANDARD");

        spark.config().setReportName(reportName);
        spark.config().setDocumentTitle(docTitle);
        spark.config().setTheme(resolveTheme(themeProp)); // STANDARD or DARK
        // You can also enable offline mode if needed (embeds resources)
        // spark.config().setOfflineMode(true);

        // Build ExtentReports and attach reporter
        ExtentReports er = new ExtentReports();
        er.attachReporter(spark);

        // Add environment/system info (shown in the report)
        er.setSystemInfo("OS", System.getProperty("os.name"));
        er.setSystemInfo("OS Version", System.getProperty("os.version"));
        er.setSystemInfo("Java", System.getProperty("java.version"));
        er.setSystemInfo("User", System.getProperty("user.name"));

        // Add any CI-specific info if present
        setIfPresent(er, "CI", System.getenv("CI"));
        setIfPresent(er, "Build Number", System.getenv("BUILD_NUMBER"));
        setIfPresent(er, "Branch", System.getenv("GIT_BRANCH"));
        setIfPresent(er, "Commit", System.getenv("GIT_COMMIT"));

        return er;
    }

    private static String getOrDefault(String value, String fallback) {
        return (value == null || value.isBlank()) ? fallback : value.trim();
    }

    private static Theme resolveTheme(String themeProp) {
        try {
            return Theme.valueOf(themeProp.toUpperCase());
        } catch (Exception e) {
            return Theme.STANDARD;
        }
    }

    private static void setIfPresent(ExtentReports er, String key, String value) {
        if (Objects.nonNull(value) && !value.isBlank()) {
            er.setSystemInfo(key, value);
        }
    }
}