package com.qtc.tests;

import com.qtc.base.AuthenticatedBaseTest;
import com.qtc.pages.HomePage;
import com.qtc.pages.OpportunityPage;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.testng.annotations.Test;


public class AccountLinkDebugTest extends AuthenticatedBaseTest{
    @Test
    public void dumpAccountLinkOnRecordPage() throws Exception{
        String name="QA_Opp_"+LocalDateTime.now().format(DateTimeFormatter.ofPattern("M/d/yyyy"));
        String closeDate = LocalDate.now().plusDays(30).format(DateTimeFormatter.ofPattern("M/d/yyyy"));
        OpportunityPage opportunities = new HomePage(driver).goToOpportunities();
        opportunities.openNewForm()
                .fillName(name)
                .fillCloseDate(closeDate)
                .selectStage("Prospecting")
                .selectAccount("QA_Acme Test Co")
                .save();
        opportunities.onRecordPage();
        String html= opportunities.debugHtmlAround("QA_Acme Test Co",4);
        Files.writeString(Paths.get("target","account-link-dump.html"),html);
    }
}