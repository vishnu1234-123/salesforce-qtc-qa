package com.qtc.base;

import com.qtc.config.Config;
import com.qtc.pages.LoginPage;
import java.net.URI;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public final class SessionManager{
    private static List<Map<String,Object>> savedCookies;
    private static String origin;

    private SessionManager(){

    }

    public static synchronized String origin(){
        ensureLoggedIn();
        return origin;
    }

    public static synchronized void applyTo(WebDriver driver){
        ensureLoggedIn();
        ChromeDriver chrome=(ChromeDriver) driver;
        for(Map<String,Object> saved:savedCookies){
            chrome.executeCdpCommand("Network.setCookie",toSetCookieParams(saved));
        }
        driver.get(origin+"/lightning/page/home");

    }

    @SuppressWarnings("unchecked")
    public static List<Map<String,Object>> castCookies(Object raw){
        return new ArrayList<>((List<Map<String,Object>>) raw);
    }
    private static void ensureLoggedIn(){
        if(savedCookies!=null){
            return;
        }

        WebDriver loginDriver=new ChromeDriver();
        try{
            loginDriver.manage().window().maximize();
            LoginPage login = new LoginPage(loginDriver).open();
            login.attemptLogin(Config.username(),Config.password());
            login.completeVerificationIfAsked(Config.totpSecret());
            if(!login.reachedLightning()){
                throw new IllegalStateException("Could not log in to create the shared session");
            }
            new WebDriverWait(loginDriver,Duration.ofSeconds(30)).until(d->d.getCurrentUrl().contains(".lightning.force.com"));
            URI current=URI.create(loginDriver.getCurrentUrl());
            origin=current.getScheme()+"://"+current.getHost();
            Map<String,Object> result=((ChromeDriver) loginDriver).executeCdpCommand("Network.getAllCookies",new HashMap<>());
            savedCookies=castCookies(result.get("cookies"));
        }finally {
            loginDriver.quit();
        }
    }

    private static Map<String,Object> toSetCookieParams(Map<String,Object> saved){
        Map<String,Object> params=new HashMap<>();
        String name=String.valueOf(saved.get("name"));
        String domain=String.valueOf(saved.get("domain"));
        params.put("name",name);
        params.put("value",saved.get("value"));
        params.put("path",saved.get("path"));
        params.put("secure",saved.get("secure"));
        params.put("httpOnly",saved.get("httpOnly"));
        if(name.startsWith("__HOST")){
            params.put("url","https://" + domain.replaceFirst("^\\.", "")+"/");
        }else{
            params.put("domain",domain);
        }
        Object sameSite=saved.get("sameSite");
        if(sameSite!=null){
            params.put("sameSite",sameSite);
        }
        Object expires=saved.get("expires");
        if (expires instanceof Number && ((Number) expires).doubleValue()>0){
            params.put("expires",expires);
        }
        return params;
    }


}