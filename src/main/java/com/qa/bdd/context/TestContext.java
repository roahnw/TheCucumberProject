package com.qa.bdd.context;

import com.qa.bdd.managers.Functions;
import com.qa.bdd.managers.VariableManager;

public class TestContext {

    public VariableManager variableManager;
    public Functions functions;

    public TestContext() {
        variableManager = new VariableManager();
        functions = new Functions();
    }
}
