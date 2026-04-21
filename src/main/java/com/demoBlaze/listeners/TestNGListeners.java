package com.demoBlaze.listeners;

import com.demoBlaze.FileUtils;
import com.demoBlaze.Utils.dataReader.PropertyReader;
import com.demoBlaze.Utils.logs.LogsManager;
import com.demoBlaze.Utils.report.AllureAttachmentManager;
import com.demoBlaze.Utils.report.AllureConstants;
import com.demoBlaze.Utils.report.AllureEnvironmentManager;
import com.demoBlaze.Utils.report.AllureReportGenerator;
import com.demoBlaze.drivers.UITest;
import com.demoBlaze.drivers.WebdriverProvider;
import com.demoBlaze.media.ScreenshotManager;
import com.demoBlaze.validations.Validation;
import org.openqa.selenium.WebDriver;
import org.testng.*;

import java.io.File;

public class TestNGListeners implements IExecutionListener, ITestListener, IInvokedMethodListener {

    public void onExecutionStart() {
        LogsManager.logInfo("Test execution started.");
        CleanTestOutputDirectory();
        LogsManager.logInfo("directory Clean finished.");
        CreateTestOutputDirectory();
        LogsManager.logInfo("directory Create finished.");
        PropertyReader.loadProperties();
        LogsManager.logInfo("properties loaded successfully.");
        AllureEnvironmentManager.setEnvironmentVariables();
        LogsManager.logInfo("Allure environment variables set successfully.");
    }


    public void onExecutionFinish() {
        AllureReportGenerator.generateReport(false);
        AllureReportGenerator.copyHistoryReport();
        AllureReportGenerator.generateReport(true);
        AllureReportGenerator.openReport(AllureReportGenerator.renameReport());
        LogsManager.logInfo("Test execution finished. Allure report generated and opened successfully.");
    }

    public void beforeInvocation(IInvokedMethod method, ITestResult testResult) {
        if (method.isTestMethod()) {
            LogsManager.logInfo("Starting test: " + method.getTestMethod().getMethodName());
        }
    }

    public void afterInvocation(IInvokedMethod method, ITestResult testResult) {
        if (method.isTestMethod()) {
            Object testInstance = testResult.getInstance();
            if (testInstance.getClass().isAnnotationPresent(UITest.class)) {
                if (testInstance instanceof WebdriverProvider provider) {
                    WebDriver driver = provider.getWebDriver();
                    switch (testResult.getStatus()) {
                        case ITestResult.SUCCESS ->
                                ScreenshotManager.captureScreenShot(driver, "passed_" + testResult.getName());
                        case ITestResult.FAILURE ->
                                ScreenshotManager.captureScreenShot(driver, "failed_" + testResult.getName());
                        case ITestResult.SKIP ->
                                ScreenshotManager.captureScreenShot(driver, "Skipped_" + testResult.getName());
                    }
                }
            }
            Validation.assertAll(testResult);
            AllureAttachmentManager.attachLogs();
        }
    }



    public void onTestSuccess(ITestResult result) {

        LogsManager.logInfo("Test passed: " + result.getMethod().getMethodName());
    }


    public void onTestFailure(ITestResult result) {
        LogsManager.logInfo("Test failed: " + result.getMethod().getMethodName());
    }


    public void onTestSkipped(ITestResult result) {
        LogsManager.logInfo("Test skipped: " + result.getMethod().getMethodName());
    }

    private void CleanTestOutputDirectory(){
        FileUtils.cleanDirectory(AllureConstants.RESULTS_FOLDER.toFile());
        FileUtils.cleanDirectory(new File(ScreenshotManager.SCREENSHOT_DIR));
        FileUtils.cleanDirectory(new File("src/test/resources/downloads/"));
        FileUtils.ForceDeleteDirectory(new File(LogsManager.LOGS_PATH + File.separator + "logs.log"));

    }

    private void CreateTestOutputDirectory(){

        FileUtils.createDirectory(ScreenshotManager.SCREENSHOT_DIR);
        FileUtils.createDirectory("src/test/resources/downloads/");
    }
}
