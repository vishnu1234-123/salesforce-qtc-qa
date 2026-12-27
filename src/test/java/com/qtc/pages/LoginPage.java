package com.qtc.pages;

import com.qtc.config.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import com.qtc.util.TotpGenerator;

public class LoginPage extends BasePage{


    private final By usernameBox=By.id("username");
    private final By passwordBox=By.id("password");
    private final By loginButton=By.id("Login");
    private final By errorBox=By.id("error");
    private final By verifyCodeBox=By.id("tc");
    private final By verifyButton=By.id("save");

    public LoginPage(WebDriver driver){
        super(driver);
    }

    public LoginPage open(){
        driver.get(Config.baseUrl());
        visible(usernameBox);
        return this;
    }

    public LoginPage submitUsername(String username){
        type(usernameBox,username);
        click(loginButton);
        return this;

    }

    public LoginPage submitPassword(String password){
        visible(passwordBox);
        type(passwordBox,password);
        click(loginButton);
        return this;
    }

    public LoginPage attemptLogin(String username,String password){
        submitUsername(username);
        if(!username.isEmpty()){
            submitPassword(password);
        }
        return this;
    }

    public String errorText(){
        return textOf(errorBox);
    }

    public boolean reachedLightning(){
        wait.until(ExpectedConditions.urlContains("lightning"));
        return driver.getCurrentUrl().contains("lightning");
    }

    public boolean onLightningNow(){
        return driver.getCurrentUrl().contains("lightning");
    }

    public void completeVerificationIfAsked(String totpSecret) {
        wait.until(d -> d.getCurrentUrl().contains("lightning") || !d.findElements(verifyCodeBox).isEmpty());
        if (driver.findElements(verifyCodeBox).isEmpty()) {
            return;
        }
        waitForFreshCodeWindow();
        type(verifyCodeBox, TotpGenerator.currentCode(totpSecret));
        click(verifyButton);
    }

    public void waitForFreshCodeWindow(){
        long left=TotpGenerator.secondsLeftInWindow();
        if (left<4){
            try{
                Thread.sleep((left+1)*1000);
            }catch(InterruptedException e){
                Thread.currentThread().interrupt();
            }
        }
    }
}