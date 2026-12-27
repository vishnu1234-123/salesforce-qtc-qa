package com.qtc.tests;

import com.qtc.util.TotpGenerator;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TotpTest {

    @Test
    public void matchesPublishedRfc6238Vector() {
        String rfcSecret = "GEZDGNBVGY3TQOJQGEZDGNBVGY3TQOJQ";
        Assert.assertEquals(TotpGenerator.codeAt(rfcSecret, 59L), "287082");
    }
}
