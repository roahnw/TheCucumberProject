package com.qa.bdd.hooks;

import com.qa.bdd.context.TestContext;
import com.qa.bdd.managers.VariableManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hook {
    private TestContext testContext;

    public Hook(TestContext testContext) {
        this.testContext = new TestContext();
    }

    @Before
    public void setUp() {
        System.out.println("Test is starting...");
    }

    @After
    public void tearDown() {
        System.out.println("Test is ending...");
    }
}