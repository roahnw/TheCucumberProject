package com.qa.bdd.managers;

public class Functions {


    public String randomNumber(int size) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < size; i++) {
            int digit = (int) (Math.random() * 10);
            sb.append(digit);
        }
        System.out.println("Generated Random Number: " + sb.toString());
        return sb.toString();
    }

    public String randomAlphaNumber(int size) {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < size; i++) {
            int index = (int) (Math.random() * chars.length());
            sb.append(chars.charAt(index));
        }
        System.out.println("Generated Random Alphanumeric String: " + sb.toString());
        return sb.toString();
    }

    public String randomChar(int size) {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < size; i++) {
            int index = (int) (Math.random() * chars.length());
            sb.append(chars.charAt(index));
        }
        System.out.println("Generated Random Alphabetic String: " + sb.toString());
        return sb.toString();
    }

    public String callFunction(String function) {
        String functionName = function.substring(function.indexOf("func.") + 5).toLowerCase();

        if(functionName.startsWith("randomnum")) {
            int size = Integer.parseInt(functionName.substring(functionName.indexOf("(") + 1, functionName.indexOf(")")));
            return randomNumber(size);
        }
        else if(functionName.startsWith("randomalphanum")) {
            int size = Integer.parseInt(functionName.substring(functionName.indexOf("(") + 1, functionName.indexOf(")")));
            return randomAlphaNumber(size);
        }
        else if(functionName.startsWith("randomchar")) {
            int size = Integer.parseInt(functionName.substring(functionName.indexOf("(") + 1, functionName.indexOf(")")));
            return randomChar(size);
        }
        return null;
    }

}
