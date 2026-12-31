package com.qtc.pages;

import java.math.BigDecimal;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;


public class OpportunityPage extends BasePage{

    private static final String STAGE_BUTTON="button[role='combobox'][aria-label='Stage']";
    private static final String PROBABILITY_BOX="input[name='Probability']";

    public OpportunityPage(WebDriver driver){
        super(driver);
    }

    public OpportunityPage openNewForm(){
        deepClick("div[title='New'],button[name='NewOpportunity']");
        deepWaitVisible("input[name='Name']");
        return this;
    }

    public OpportunityPage selectStage(String stage){
        deepClick(STAGE_BUTTON);
        deepClick("lightning-base-combobox-item[data-value='" + stage + "']");
        return this;
    }

    public String currentProbability(){
        String value=deepValueNow(PROBABILITY_BOX);
        return value==null?"(probability box not visible)":value;
    }

    public boolean waitForProbability(int expected){
        try{
            return wait.until(d->{
                Integer shown=toInt(deepValueNow(PROBABILITY_BOX));
                return shown!=null && shown==expected;
            });
        }catch(TimeoutException e){
            return false;
        }
    }

    public static Integer toInt(String raw){
        if(raw==null){
            return null;
        }
        String digits=raw.replaceAll("[^0-9.]","");
        if(digits.isEmpty()){
            return null;
        }
        return new BigDecimal(digits).intValue();
    }


    public OpportunityPage fillName(String name){
        deepType("input[name='Name']",name);
        return this;
    }

    public OpportunityPage fillCloseDate(String date){
        deepType("input[name='CloseDate']",date);
        return this;
    }

    public OpportunityPage selectAccount(String accountName){
        String box="input[role='combobox'][placeholder*='Search Accounts']";
        deepClick(box);
        deepTypeKeepFocus(box,accountName);
        deepClick("lightning-base-combobox-formatted-text[title='"+accountName+"']");
        return this;
    }

    public OpportunityPage save(){
        deepClick("button[name='SaveEdit']");
        return this;
    }

    public boolean onRecordPage() {
        wait.until(org.openqa.selenium.support.ui.ExpectedConditions.urlMatches(
                ".*/lightning/r/(Opportunity/)?006[A-Za-z0-9]{12,15}.*"));
        return true;
    }

    public boolean showsText(String text){
        try{
            wait.until(d->!deepHtmlAroundTextNow(text,0).isEmpty());
            return true;
        }catch(TimeoutException e){
            return false;
        }
    }

    public boolean showsAccountLink(String accountName){
        try{
            wait.until(d->deepHasVisibleWithText("records-hoverable-link",accountName));
            return true;
        }catch(TimeoutException e){
            return false;
        }
    }

    public String debugHtmlAround(String text,int levels){
        wait.until(d->!deepHtmlAroundTextNow(text,0).isEmpty());
        return deepHtmlAroundTextNow(text,levels);
    }

}