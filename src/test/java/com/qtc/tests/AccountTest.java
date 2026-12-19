package com.qtc.tests;

import com.qtc.base.BaseTest;
import com.qtc.config.Config;
import com.qtc.pages.AccountPage;
import com.qtc.pages.HomePage;
import com.qtc.pages.LoginPage;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AccountTest extends BaseTest{
    @Test
    public void newAccountAppearsInAccountList(){
        LoginPage login=new LoginPage(driver).open();
        login.attemptLogin(Config.username(),Config.password());
        Assert.assertTrue(login.reachedLightning(),"login did not reach Lightning");

        HomePage home=new HomePage(driver);
        AccountPage accounts=home.goToAccounts();

        String name="QA_Auto_"+LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        accounts.createAccount(name);
        Assert.assertTrue(accounts.onRecordPage(),"did not land on the new record page");
        home.goToAccounts();
        Assert.assertTrue(accounts.hasAccountLink(name), "account [" + name + "] not found in the list");

    }
}

