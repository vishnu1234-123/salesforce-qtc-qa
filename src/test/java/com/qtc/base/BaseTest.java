 package com.qtc.base;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestResult;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public abstract class BaseTest{
    protected WebDriver driver;

    @BeforeMethod
    public void setUp(){
        driver=new ChromeDriver();
        driver.manage().window().maximize();
    }

    @AfterMethod(alwaysRun =true)
    public void tearDown(ITestResult result){
        if(driver!=null){
            if(result.getStatus()==ITestResult.FAILURE){
                saveEvidence(result);
            }
            driver.quit();
        }
    }

    private void saveEvidence(ITestResult result){
        try{
            Path dir=Paths.get("target","screenshots");
            Files.createDirectories(dir);
            File shot=((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Path target=dir.resolve(result.getMethod().getMethodName()+".png");
            Files.copy(shot.toPath(),target,StandardCopyOption.REPLACE_EXISTING);
            System.out.println("FAILED at URL: "+driver.getCurrentUrl());
            System.out.println("Screenshot saved: "+target.toAbsolutePath());
        }catch (IOException | RuntimeException e){
            System.out.println("Could not save screenshot: "+e.getMessage());
        }
    }
}