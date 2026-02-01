package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        MathLogger logger = new MathLogger();
        SecurityValidator validator = new SecurityValidator();
        AdvancedCalculator advancedCalculator = new AdvancedCalculator(logger,validator);
        float result = advancedCalculator.add(1,2);
        System.out.println(result);
    }
}