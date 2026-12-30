package com.qtc.tests;

import com.qtc.base.AuthenticatedBaseTest;
import com.qtc.pages.HomePage;
import com.qtc.pages.OpportunityPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;


public class OpportunityStageTest extends AuthenticatedBaseTest{

    @DataProvider(name="stageProbabilities")
    public Object[][] stageProbabilities(){
        return new Object[][]{
                {"Prospecting", 10},
                {"Qualification", 10},
                {"Needs Analysis", 20},
                {"Value Proposition", 50},
                {"Id. Decision Makers", 60},
                {"Perception Analysis", 70},
                {"Proposal/Price Quote", 75},
                {"Negotiation/Review", 90},
                {"Closed Won", 100}
        };
    }

    @Test(dataProvider="stageProbabilities")
    public void stageSetsExpectedProbability(String stage,int expectedProbability){
        OpportunityPage opportunities=new HomePage(driver).goToOpportunities();
        opportunities.openNewForm();
        opportunities.selectStage(stage);

        Assert.assertTrue(opportunities.waitForProbability(expectedProbability),
                "Stage [" + stage + "] should give " + expectedProbability
                        + "% but the Probability box shows [" + opportunities.currentProbability() + "]");
    }
}