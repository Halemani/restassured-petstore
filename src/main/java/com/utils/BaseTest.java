package com.utils;

import java.lang.reflect.Method;

import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

public class BaseTest {

    // To be shared across all tests
    private static ExtentReports extent;
    private static final ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

    @BeforeSuite(alwaysRun = true)
    public void setupSuite() {
        // Suite level extent report
        extent = ExtentManager.createInstance("petstore-extent-report.html");
        // extent.setSystemInfo("Suite Name", context.getSuite().getName());
        extent.setSystemInfo("Suite Name", "something");
    }

    @BeforeMethod(alwaysRun = true)
    public void startTest(Method testMethod) {
        // New test for the current thread
        ExtentTest currTest = extent.createTest(testMethod.getDeclaringClass().getSimpleName() + " - " + testMethod.getName());
        extentTest.set(currTest);
    }

    public static ExtentTest getReporter() {
        return extentTest.get();
    }

    @AfterMethod(alwaysRun=true)
    public void logTestResults(ITestResult result) throws Exception {
        // Log results of the current thread's test
        switch (result.getStatus()) {
            case ITestResult.FAILURE ->
                extentTest.get().fail(result.getThrowable());
            case ITestResult.SUCCESS ->
                extentTest.get().pass("Test passed: " + result.getName());
            case ITestResult.SKIP ->
                extentTest.get().pass("Test skipped: " + result.getName());
            default -> {
                extentTest.get().pass("Switch default: " + result.getName());
            }
        }
    }

    @AfterSuite(alwaysRun=true)
    public void tearDownSuite(){
        // Flush report after tests in the suite
        if ( extent != null){
            extent.flush();
        }
    }

    public void validationLogger(String actual, String expected, String message) {
        try {
            Assert.assertEquals(actual, expected);
            getReporter().log(Status.PASS, message + " | Expected: " + expected + " | Actual: " + actual);
        } catch (AssertionError e) {
            getReporter().log(Status.FAIL, message + " | " + e.getMessage());
            throw (e);
        }
    }

    public void validationLogger(int actual, int expected, String message) {

        try {
            Assert.assertEquals(actual, expected);
            getReporter().log(Status.PASS, message + " | Expected: " + expected + " | Actual: " + actual);
        } catch (AssertionError e) {
            getReporter().log(Status.FAIL, message + " | " + e.getMessage());
            throw (e);
        }
    }

}
