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

    public AccountPage saveEmptyAccount(){
        deepClick("div[title='New']");
        deepWaitVisible("input[name='Name']");
        deepClick("button[name='SaveEdit']");
        return this;
    }

    public String errorBannerTitle(){
        return deepText("records-record-edit-error-header h2");
    }

    public String errorBannerFields(){
        return deepText("records-record-edit-error ul.errorsList");
    }

    public String nameFieldMessage(){
        return deepText("div[data-help-message][data-name='Name']");
    }

    public boolean nameFieldMarkedInvalid(){
        try{
            deepWaitVisible("input[name='Name'][aria-invalid='true']");
            return true;
        }catch (TimeoutException e){
            return false;
        }
    }
}
