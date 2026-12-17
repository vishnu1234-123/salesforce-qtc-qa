package com.qtc.pages;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;


public abstract class BasePage{

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    // functionalites in a base page type,click,check visibility,gettext
    protected BasePage(WebDriver driver){
        this.driver=driver;
        this.wait=new WebDriverWait(driver,Duration.ofSeconds(30));
    }

    protected WebElement visible(By locator){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
    protected void type(By locator,String text){
        WebElement box=visible(locator);
        box.clear();
        box.sendKeys(text);
    }
    protected void click(By locator){
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected String textOf(By locator){
        return visible(locator).getText();
    }
}