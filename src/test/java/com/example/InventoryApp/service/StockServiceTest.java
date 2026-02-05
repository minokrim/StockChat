package com.example.InventoryApp.service;

import static org.junit.jupiter.api.Assertions.fail;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

public class StockServiceTest {
    @BeforeAll
    static void initAll(){}

    @BeforeEach
    void init(){}

    @Test
    void passTest(){}

    @Test
    @Disabled
    void skipTest(){}

    @Test
    void abortedTest(){
        assumeTrue("abc".contains("z"));
        fail("Test should have been aborted");
    }

    @AfterEach
    void tearDown(){}

    @AfterAll
    static void tearDownAll(){}
}
