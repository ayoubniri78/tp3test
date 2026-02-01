package org.example;

public class SecurityValidator {
    public boolean isOperationAllowed(String opreation , float a , float b){
        if(opreation.equalsIgnoreCase("divide") && b==0){
            return false;
        }
        if(opreation.equalsIgnoreCase("power") && b<0 && Math.abs(b)>100){
            return false;
        }
        if(opreation.equalsIgnoreCase("modulo") && b==0){
            return false;
        }

        return true;
    }
}
