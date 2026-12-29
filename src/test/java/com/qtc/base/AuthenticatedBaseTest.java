package com.qtc.base;

import java.time.Duration;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;

public abstract class AuthenticatedBaseTest extends BaseTest{
    @BeforeMethod
    public void useSharedSession(){
        SessionManager.applyTo(driver);
        new WebDriverWait(driver,Duration.ofSeconds(30)).until(d->d.getCurrentUrl().startsWith(SessionManager.origin()+"/"));
    }

}