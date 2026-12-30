package com.qtc.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage{

    public HomePage(WebDriver driver){
        super(driver);
    }

    public AccountPage goToAccounts(){
        deepClick("a[title='Accounts']");
        return new AccountPage(driver);
    }

    public ContactPage goToContacts(){
        deepClick("a[title='Contacts']");
        return new ContactPage(driver);
    }

    public OpportunityPage goToOpportunities(){
        deepClick("a[title='Opportunities']");
        return new OpportunityPage(driver);
    }
}