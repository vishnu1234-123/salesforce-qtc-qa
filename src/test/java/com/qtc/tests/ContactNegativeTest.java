package com.qtc.tests;

import com.qtc.base.AuthenticatedBaseTest;
import com.qtc.pages.ContactPage;
import com.qtc.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ContactNegativeTest extends AuthenticatedBaseTest{

    @Test
    public void contactWithoutLastNameIsRejected(){
        HomePage home=new HomePage(driver);
        ContactPage contacts=home.goToContacts();

        contacts.saveEmptyContact();

        Assert.assertTrue(contacts.errorBannerTitle().contains("We hit a snag"), "error banner title");
        Assert.assertTrue(contacts.errorBannerFields().contains("Name"), "banner should list the Name field group");
        String message = contacts.lastNameFieldMessage();
        Assert.assertTrue(message.contains("Last Name"), "inline message should identify Last Name, was: " + message);
        Assert.assertTrue(message.contains("Complete this field."), "inline message text, was: " + message);
        Assert.assertTrue(contacts.lastNameFieldMarkedInvalid(), "field should be marked aria-invalid");
        Assert.assertFalse(driver.getCurrentUrl().matches(".*/lightning/r/(Contact/)?003[A-Za-z0-9]{12,15}.*"),
                "no contact record should have been created");

    }
}