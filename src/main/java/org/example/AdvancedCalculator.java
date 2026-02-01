package org.example;

public class AdvancedCalculator {
    private final MathLogger logger;
    private final SecurityValidator validator;

    public AdvancedCalculator(MathLogger logger, SecurityValidator validator) {
        this.logger = logger;
        this.validator = validator;
    }

    public float add(float a ,float b){
        if (!validator.isOperationAllowed("add",a,b))
            throw new ArithmeticException("Verfier tes input");
        float result = a+b;
        logger.log("add",result);
        return result;
    }

    public float substract(float a ,float b){
        if (!validator.isOperationAllowed("substract",a,b))
            throw new ArithmeticException("Verfier tes input");
        float result = a-b;
        logger.log("substract",result);
        return result;
    }
    public float multiply(float a ,float b){
        if (!validator.isOperationAllowed("multiply",a,b))
            throw new ArithmeticException("Verfier tes input");
        float result = a*b;
        logger.log("multiply",result);
        return result;
    }

    public float divide(float a ,float b){
        if (!validator.isOperationAllowed("divide",a,b))
            throw new ArithmeticException("Verfier tes input");
        float result = a/b;
        logger.log("divide",result);
        return result;
    }
    public float power(float a ,float b){
        if (!validator.isOperationAllowed("power",a,b))
            throw new ArithmeticException("Verfier tes input");
        float result = (float) Math.pow(a,b);
        logger.log("power",result);
        return result;
    }

    public boolean isEven(float a){
        return a%2==0?true:false;
    }
    public float absoluteValue(float a){
        float result = Math.abs(a);
        logger.log("absoluteValue",result);
        return result;
    }
    public float modulo(float a,float b){
        if (!validator.isOperationAllowed("modulo",a,b))
            throw new ArithmeticException("Verfier tes input");
        float result = a%b;
        logger.log("modulo",result);
        return result;
    }




}
