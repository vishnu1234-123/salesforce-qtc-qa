package com.qtc.tests;

import com.qtc.config.Config;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest{

    private WebDriver driver;

    @BeforeMethod
    public void setUp(){
        driver=new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void validLoginReachesLightning(){
        driver.get(Config.baseUrl());
        driver.findElement(By.id("username")).sendKeys(Config.username());
        driver.findElement(By.id("Login")).click();
        driver.findElement(By.id("password")).sendKeys(Config.password());
        driver.findElement(By.id("Login")).click();

        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));
        wait.until(ExpectedConditions.urlContains("lightning"));
        Assert.assertTrue(driver.getCurrentUrl().contains("lightning"));
    }

    @AfterMethod
    public void tearDown(){
        if(driver!=null){
            driver.quit();
        }
    }

}