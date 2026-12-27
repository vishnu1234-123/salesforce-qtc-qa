package com.qtc.tests;

import com.qtc.base.BaseTest;
import com.qtc.config.Config;
import com.qtc.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest{

    @Test
    public void validLoginReachesLightning(){
        LoginPage login=new LoginPage(driver).open();
        login.attemptLogin(Config.username(),Config.password());
        login.completeVerificationIfAsked(Config.totpSecret());
        Assert.assertTrue(login.reachedLightning());
    }



}