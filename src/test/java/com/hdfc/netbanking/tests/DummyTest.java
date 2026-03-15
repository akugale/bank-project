package com.hdfc.netbanking.tests;

import org.testng.annotations.Test;

import com.hdfc.netbanking.base.BaseTest;

public class DummyTest extends BaseTest {

    @Test
    public void dummyTest() {
        System.out.println("Dummy test running on thread: "
                + Thread.currentThread().getId());
    }
}
