package com.qtc.tests;

import com.qtc.base.AuthenticatedBaseTest;
import com.qtc.pages.AccountPage;
import com.qtc.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;


public class AccountNegativeTest extends AuthenticatedBaseTest{

    @Test
    public void accountWithoutNameIsRejected(){
        HomePage home=new HomePage(driver);
        AccountPage accounts=home.goToAccounts();
        accounts.saveEmptyAccount();
        Assert.assertTrue(accounts.errorBannerTitle().contains("We hit a snag"),"error banner title");
        Assert.assertTrue(accounts.errorBannerFields().contains("Account Name"),"banner should be Account name");
        Assert.assertTrue(accounts.nameFieldMessage().contains("Complete this field."),"inline field message");
        Assert.assertTrue(accounts.nameFieldMarkedInvalid(),"field should be marked aria-invalid");
        Assert.assertFalse(driver.getCurrentUrl().matches(".*/lightning/r/(Account/)?001[A-Za-z0-9]{12,15}.*"),"no account record should have been created");
    }
}