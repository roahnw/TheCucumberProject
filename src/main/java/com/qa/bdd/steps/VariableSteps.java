package com.qa.bdd.steps;

import com.qa.bdd.context.TestContext;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import org.testng.Assert;

public class VariableSteps {

    private final TestContext testContext;

    public VariableSteps(TestContext testContext) {
        this.testContext = testContext;
    }

    @Given("I set variable")
    public void iSetVariables(DataTable dataTable) {
        for (int i = 0; i < dataTable.asLists().size(); i++) {
            // Access each row
            String key = dataTable.asLists().get(i).get(0); // First column
            String value = dataTable.asLists().get(i).get(1); // Second column
            testContext.variableManager.setVariable(key, value); // Store
        }
    }

    @Given("I print variable")
    public void iPrintVariables(DataTable dataTable) {
        for (int i = 0; i < dataTable.asLists().size(); i++) {
            // Access each row
            String key = dataTable.asLists().get(i).get(0); // First column
            String value = testContext.variableManager.getVariable(key); // Retrieve
            System.out.println(key + " = ["+ value+"]"); // Print
        }
    }

    @Given("^I (validate|save|validate and save) variable$")
    public void saveAndValidateVariables(String action,DataTable dataTable) {
        if(action.equalsIgnoreCase("validate")) {
            for (int i = 0; i < dataTable.asLists().size(); i++) {
                // Access each row
                String key = dataTable.asLists().get(i).get(0); // First column
                String value = dataTable.asLists().get(i).get(1); // Second column
                String storedValue = testContext.variableManager.getVariable(key); // Retrieve
                Assert.assertEquals(storedValue, value, "Validation failed for variable: " + key);
            }
        }
        else if(action.equalsIgnoreCase("save")) {
            for (int i = 0; i < dataTable.asLists().size(); i++) {
                // Access each row
                String key = dataTable.asLists().get(i).get(0); // First column
                String value = dataTable.asLists().get(i).get(1); // Second column
                testContext.variableManager.setVariable(key, value); // Store
            }
        }
        else if(action.equalsIgnoreCase("validate and save")) {
            for (int i = 0; i < dataTable.asLists().size(); i++) {
                // Access each row
                String type = dataTable.asLists().get(i).get(0); // First column
                String key = dataTable.asLists().get(i).get(1); // Second column
                String value = dataTable.asLists().get(i).get(2); // Third column
                if(type.equalsIgnoreCase("validate")) {
                    String storedValue = testContext.variableManager.getVariable(key); // Retrieve
                    Assert.assertEquals(storedValue, value, "Validation failed for variable: " + key);
                }
                else if(type.equalsIgnoreCase("save")) {
                    testContext.variableManager.setVariable(key, value); // Store
                }
                else
                {
                    throw new RuntimeException("1st column must be 'validate' or 'save'");
                }
            }
        }
    }

}
