package com.qtc.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AccountPage extends BasePage{


    public AccountPage(WebDriver driver){
        super(driver);
    }

    public AccountPage createAccount(String accountName){
        deepClick("div[title='New']");
        deepType("input[name='Name']",accountName);
        deepClick("button[name='SaveEdit']");
        return this;
    }

    public boolean onRecordPage(){
        wait.until(ExpectedConditions.urlMatches(".*/lightning/r/(Account/)?001[A-Za-z0-9]{12,15}.*"));
        return true;
    }

    public boolean hasAccountLink(String accountName){
        try{
            deepWaitVisible("a[title='"+accountName+ "']");
            return true;
        }catch (TimeoutException e){
            return false;
        }
    }
}
