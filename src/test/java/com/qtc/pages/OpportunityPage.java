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
}