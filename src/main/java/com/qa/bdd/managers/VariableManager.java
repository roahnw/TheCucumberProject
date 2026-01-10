package com.qa.bdd.managers;
import java.util.Map;

public class VariableManager {

    private Map<String, String> variables;

    public VariableManager() {
        this.variables = new java.util.HashMap<String,String>();
    }

    public void setVariable(String key, String value) {
        if(value.startsWith("${func.")) {
            String newValue = getSimpleVariable(value);
            value = new Functions().callFunction(newValue);
        }
        variables.put(key, value);
        System.out.println("Set variable: " + key + " = " + value);
    }

    public String getVariable(String key) {
        String newKey = getSimpleVariable(key);
        String value = variables.get(newKey);
        return value;
    }

    public void clearVariables() {
        variables.clear();
    }

    public String getSimpleVariable(String key) {
        return key.substring(key.indexOf("${") + 2, key.indexOf("}"));
    }
}
