package com.qtc.pages;

import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ContactPage extends BasePage{

    public ContactPage(WebDriver driver){
        super(driver);
    }

    public ContactPage createContact(String lastName){
        deepClick("button[name='NewContact']");
        deepType("input[name='lastName']",lastName);
        deepClick("button[name='SaveEdit']");
        return this;
    }

    public boolean onRecordPage(){
        wait.until(ExpectedConditions.urlContains("/lightning/r/Contact/"));
        return driver.getCurrentUrl().contains("/lightning/r/Contact/");
    }

    public boolean hasContactLink(String fullName){
        try{
            deepWaitVisible("a[title='"+fullName+"']");
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }
}