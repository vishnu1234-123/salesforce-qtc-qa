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
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;


public class NegativeLoginTest{
    private WebDriver driver;
    @DataProvider(name="badLogins")
    public Object[][] badLogins(){
        return new Object[][]{
            {"unknown user","nobody@example.com", "SomePass123!","Please check your username and password."},
            {"wrong password",Config.username(),"WrongPass123","Please check your username and password."},
            {"empty username","","Somepass123","Please enter your username."},
            {"empty password",Config.username(),"","Please enter your password."}
            //{"empty username and password","","","Please enter your username and password."}
        };
    }

    @BeforeMethod
    public void setUp(){
        driver=new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test(dataProvider="badLogins")
    public void badLoginShowsError(String scenario,String username,String pass,String expectedMessage){
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));
        driver.get(Config.baseUrl());
        driver.findElement(By.id("username")).sendKeys(username);
        driver.findElement(By.id("Login")).click();
        if(!username.isEmpty()){
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password")));
            driver.findElement(By.id("password")).sendKeys(pass);
            driver.findElement(By.id("Login")).click();
        }



        String shown=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("error"))).getText();
        Assert.assertTrue(shown.contains(expectedMessage),scenario + ": expected [" + expectedMessage + "] but saw [" + shown + "]");
        Assert.assertFalse(driver.getCurrentUrl().contains("lightning"),scenario + ": should not have reached the home page");
    }
    @AfterMethod
    public void tearDown(){
        if (driver!=null){
            driver.quit();
        }
    }
}
