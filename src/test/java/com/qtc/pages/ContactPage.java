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
        wait.until(ExpectedConditions.urlMatches(".*/lightning/r/(Contact/)?003[A-Za-z0-9]{12,15}.*"));
        return true;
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