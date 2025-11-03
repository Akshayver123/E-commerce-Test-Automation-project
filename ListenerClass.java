package com.ecommerce.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ListenerClass implements ITestListener {
    
    private static ExtentReports extent = ExtentManager.getInstance();
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();
    
    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest extentTest = extent.createTest(result.getMethod().getMethodName());
        test.set(extentTest);
    }
    
    @Override
    public void onTestSuccess(ITestResult result) {
        test.get().log(Status.PASS, MarkupHelper.createLabel(
            "Test Case PASSED: " + result.getName(), ExtentColor.GREEN));
    }
    
    @Override
    public void onTestFailure(ITestResult result) {
        test.get().log(Status.FAIL, MarkupHelper.createLabel(
            "Test Case FAILED: " + result.getName(), ExtentColor.RED));
        test.get().fail(result.getThrowable());
    }
    
    @Override
    public void onTestSkipped(ITestResult result) {
        test.get().log(Status.SKIP, MarkupHelper.createLabel(
            "Test Case SKIPPED: " + result.getName(), ExtentColor.ORANGE));
    }
    
    @Override
    public void onStart(ITestContext context) {
        // Test Suite start logic can be added here if needed
    }
    
    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
    }
    
    public static ExtentTest getTest() {
        return test.get();
    }
}
