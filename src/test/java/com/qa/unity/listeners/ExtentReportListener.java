package com.qa.unity.listeners;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Base64;

import org.testng.*;

import com.aventstack.extentreports.*;

import com.qa.unity.base.BaseTest;
import com.qa.unity.reporting.ExtentManager;
import com.microsoft.playwright.Page;

/**
 * TestNG listener that integrates ExtentReports (Spark) without ThreadLocal.
 * - Creates an Extent test for each TestNG test method.
 * - Captures and attaches Playwright screenshots on failures.
 * - Stores ExtentTest in ITestResult attributes (safe for parallel runs).
 */
public class ExtentReportListener implements ITestListener, ISuiteListener {

    private static final String EXTENT_ATTR = "extentTest";
    private ExtentReports extent;

    // ----------------- Suite lifecycle -----------------

    @Override
    public void onStart(ISuite suite) {
        extent = ExtentManager.getInstance();
    }

    @Override
    public void onFinish(ISuite suite) {
        if (extent != null) {
            extent.flush();
        }
        String path = ExtentManager.getReportPath();
        if (path != null) {
            System.out.println("[ExtentReport] Report generated at: " + path);
        }
    }

    // ----------------- Test lifecycle ------------------

    @Override
    public void onTestStart(ITestResult result) {
        String displayName = buildDisplayName(result);
        ExtentTest test = extent.createTest(displayName)
                                .assignCategory(result.getMethod().getGroups());
        test.info("Class: " + result.getTestClass().getName());

        result.setAttribute(EXTENT_ATTR, test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentTest test = getTest(result);
        if (test != null) {
            test.pass("Test Passed");
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest test = getTest(result);
        if (test == null) return;

        Throwable t = result.getThrowable();
        if (t != null) {
            test.fail(t);
        } else {
            test.fail("Test failed (no throwable provided).");
        }

        // Try to capture a Playwright screenshot from the test instance's Page
        try {
            Object instance = result.getInstance();
            if (instance instanceof BaseTest) {
                Page page = ((BaseTest) instance).getPage();
                if (page != null) {
                    attachScreenshot(test, page, result);
                    // Optional: current URL for context
                    try {
                        test.info("Page URL at failure: " + page.url());
                    } catch (Exception ignore) { /* URL may fail if page already closed */ }
                } else {
                    test.warning("Playwright Page is null. Screenshot not captured.");
                }
            } else {
                test.warning("Test instance is not a BaseTest. Screenshot not captured.");
            }
        } catch (Exception e) {
            test.warning("Failed to capture screenshot: " + e.getMessage());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTest test = getTest(result);
        if (test != null) {
            Throwable t = result.getThrowable();
            if (t != null) test.skip(t);
            else test.skip("Test Skipped");
        }
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) { /* no-op */ }

    @Override
    public void onStart(ITestContext context) { /* no-op (suite-level used) */ }

    @Override
    public void onFinish(ITestContext context) { /* no-op (suite-level used) */ }

    // ----------------- Helpers -------------------------

    private ExtentTest getTest(ITestResult result) {
        Object o = result.getAttribute(EXTENT_ATTR);
        return (o instanceof ExtentTest) ? (ExtentTest) o : null;
    }

    private String buildDisplayName(ITestResult result) {
        String method = result.getMethod().getMethodName();
        Object[] params = result.getParameters();
        if (params != null && params.length > 0) {
            StringBuilder sb = new StringBuilder(method).append("(");
            for (int i = 0; i < params.length; i++) {
                sb.append(String.valueOf(params[i]));
                if (i < params.length - 1) sb.append(", ");
            }
            sb.append(")");
            return sb.toString();
        }
        return method;
    }

    /**
     * Captures a full-page screenshot via Playwright, saves it under ./reports/screenshots,
     * and embeds it into the Extent report as Base64.
     */
    private void attachScreenshot(ExtentTest test, Page page, ITestResult result) {
        try {
            String methodName = result.getMethod().getMethodName();
            String fileName = methodName + "_" + System.currentTimeMillis() + ".png";

            Path dir = Paths.get(System.getProperty("user.dir"), "reports", "screenshots");
            Files.createDirectories(dir);
            Path fullPath = dir.resolve(fileName);

            // Capture once -> bytes; write to disk and also embed base64
            byte[] bytes = page.screenshot(new Page.ScreenshotOptions().setFullPage(true));
            Files.write(fullPath, bytes);

            String base64 = Base64.getEncoder().encodeToString(bytes);

            test.info("Screenshot saved: " + fullPath.toString());
            test.fail("Failure Screenshot",
                    MediaEntityBuilder.createScreenCaptureFromBase64String(base64, fileName).build());

        } catch (Exception e) {
            test.warning("Screenshot capture failed: " + e.getMessage());
        }
    }
}