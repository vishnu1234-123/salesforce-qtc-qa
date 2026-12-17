package com.qtc.tests;

import com.qtc.config.Config;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ConfigTest {

    @Test
    public void loginSettingsArePresent(){
        Assert.assertTrue(Config.baseUrl().startsWith("https://"));
        Assert.assertFalse(Config.username().isBlank());
        Assert.assertFalse(Config.password().isBlank());
    }
}