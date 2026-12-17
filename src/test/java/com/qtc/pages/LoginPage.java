package com.qtc.pages;

import com.qtc.config.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage{


    private final By usernameBox=By.id("username");
    private final By passwordBox=By.id("password");
    private final By loginButton=By.id("Login");
    private final By errorBox=By.id("error");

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

}