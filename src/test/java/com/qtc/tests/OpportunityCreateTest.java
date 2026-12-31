package com.qtc.tests;

import com.qtc.base.AuthenticatedBaseTest;
import com.qtc.pages.HomePage;
import com.qtc.pages.OpportunityPage;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.testng.Assert;
import org.testng.annotations.Test;

public class OpportunityCreateTest extends AuthenticatedBaseTest{

    private static final String FIXTURE_ACCOUNT="QA_Acme Test Co";

    @Test
    public void opportunityCanBeCreatedAndLinkedToAnAccount(){
        String name="QA_Opp_"+LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMDD_HHmmss"));
        String closeDate=LocalDate.now().plusDays(30).format(DateTimeFormatter.ofPattern("M/d/yyyy"));

        OpportunityPage opportunities=new HomePage(driver).goToOpportunities();
        opportunities.openNewForm()
                .fillName(name)
                .fillCloseDate(closeDate)
                .selectStage("Prospecting")
                .selectAccount(FIXTURE_ACCOUNT)
                .save();
        Assert.assertTrue(opportunities.onRecordPage(), "did not land on the new opportunity record page");
        Assert.assertTrue(opportunities.showsText(name), "record page should show the opportunity name");
        Assert.assertTrue(opportunities.showsAccountLink(FIXTURE_ACCOUNT), "record page should link to the account");
    }
}