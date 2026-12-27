package com.qtc.config;

public final class Config{

    private Config(){
    }

    public static String baseUrl(){
        return require("SF_BASE_URL");
    }

    public static String username(){
        return require("SF_USERNAME");
    }

    public static String password(){
        return require("SF_PASSWORD");
    }

    public static String totpSecret(){
        return require("SF_TOTP_SECRET");
    }

    private static String require(String name){
        String value=System.getenv(name);
        if(value==null||value.isBlank()){
            throw new IllegalStateException("Missing enviornment variable "+name+". Run: source ~/.qtc-secrets");
        }
        return value;
    }
}