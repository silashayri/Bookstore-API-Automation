package com.example.bookstore.core;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.junit.jupiter.api.extension.*;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class ExtentReportExtension implements BeforeAllCallback, AfterAllCallback, BeforeEachCallback, AfterEachCallback, TestWatcher {
    private static ExtentReports extentReports;
    private static final ExtensionContext.Namespace NAMESPACE = ExtensionContext.Namespace.create("extent");

    @Override
    public void beforeAll(ExtensionContext context) throws Exception {
        if (extentReports == null) {
            Path reportsDir = Paths.get("target", "reports", "extent");
            Files.createDirectories(reportsDir);
            ExtentSparkReporter spark = new ExtentSparkReporter(reportsDir.resolve("index.html").toString());
            spark.loadXMLConfig(Paths.get("src", "test", "resources", "extent-config.xml").toFile());
            extentReports = new ExtentReports();
            extentReports.attachReporter(spark);
            extentReports.setSystemInfo("Framework", "RestAssured + JUnit5");
        }
    }

    @Override
    public void afterAll(ExtensionContext context) {
        if (extentReports != null) {
            extentReports.flush();
        }
    }

    @Override
    public void beforeEach(ExtensionContext context) {
        if (extentReports != null) {
            ExtentTest test = extentReports.createTest(context.getDisplayName());
            context.getStore(NAMESPACE).put("test", test);
        }
    }

    @Override
    public void afterEach(ExtensionContext context) {
        ExtentTest t = getTest(context);
        if (t != null) {
            String logs = RestLogBuffer.getAndReset();
            if (logs != null && !logs.isEmpty()) {
                t.info("<pre>" + escapeHtml(logs) + "</pre>");
            }
            context.getExecutionException().ifPresentOrElse(
                    ex -> t.fail(ex),
                    () -> t.pass("Test passed")
            );
        }
        context.getStore(NAMESPACE).remove("test");
    }

    @Override
    public void testSuccessful(ExtensionContext context) {

    }

    @Override
    public void testFailed(ExtensionContext context, Throwable cause) {

    }

    private ExtentTest getTest(ExtensionContext context) {
        return context.getStore(NAMESPACE).get("test", ExtentTest.class);
    }

    private static String escapeHtml(String s) {
        return s.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;");
    }
}


