package com.qtc.tests;

import com.qtc.base.BaseTest;
import com.qtc.config.Config;
import com.qtc.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;


public class NegativeLoginTest extends BaseTest{
    @DataProvider(name="badLogins")
    public Object[][] badLogins(){
        return new Object[][]{
            {"unknown user","nobody@example.com", "SomePass123!","Please check your username and password."},
            {"wrong password",Config.username(),"WrongPass123","Please check your username and password."},
            {"empty username","","Somepass123","Please enter your username."},
            {"empty password",Config.username(),"","Please enter your password."}
        };
    }


    @Test(dataProvider="badLogins")
    public void badLoginShowsError(String scenario,String username,String pass,String expectedMessage){
        LoginPage login=new LoginPage(driver).open();
        login.attemptLogin(username,pass);
        String shown=login.errorText();
        Assert.assertTrue(shown.contains(expectedMessage),
                scenario + ": expected [" + expectedMessage + "] but saw [" + shown + "]");
        Assert.assertFalse(login.onLightningNow(),
                scenario + ": should not have reached the home page");
    }
}

