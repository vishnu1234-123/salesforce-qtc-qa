package com.qtc.tests;

import com.qtc.base.BaseTest;
import com.qtc.config.Config;
import com.qtc.pages.ContactPage;
import com.qtc.pages.LoginPage;
import com.qtc.pages.HomePage;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.testng.Assert;
import org.testng.annotations.Test;


public class ContactTest extends BaseTest{

    @Test
    public void newContactAppearsInContactList(){
        LoginPage login=new LoginPage(driver).open();
        login.attemptLogin(Config.username(),Config.password());
        Assert.assertTrue(login.reachedLightning(),"login did not reach Lightning");

        HomePage home=new HomePage(driver);
        ContactPage contacts=home.goToContacts();

        String lastName="QA_Contact_"+LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        contacts.createContact(lastName);
        Assert.assertTrue(contacts.onRecordPage(),"did not land on the new contact page");
        home.goToContacts();
        Assert.assertTrue(contacts.hasContactLink(lastName),"contact ["+lastName+ "] not found in the list");

    }

}