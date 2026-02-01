package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyFloat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AdvancedCalculatorTest {


    @Mock
    private MathLogger logger;

    @Mock
    SecurityValidator validator;

    @InjectMocks
    private AdvancedCalculator calculator;

    @Test
    void add() {
        //arrange
        when(validator.isOperationAllowed("add", 2f, 3f)).thenReturn(true);
        //act
        float result=calculator.add(2,3);
        //assert
        assertEquals(5,result);
        verify(logger).log("add",result);
    }

    @Test
    void substrct(){
        //arrange
        when(validator.isOperationAllowed("substract",2f,3f)).thenReturn(true);
        //act
        float result = calculator.substract(2,3);
        //assert
        assertEquals(-1,result);
        verify(logger).log("substract",result);
    }

    @Test
    void multiply(){
        //arrange
        when(validator.isOperationAllowed("multiply",2f,3f)).thenReturn(true);
        //act
        float result = calculator.multiply(2,3);
        //assert
        assertEquals(6,result);
        verify(logger).log("multiply",result);
    }

    @Test
    void divide(){
        //arrange
        when(validator.isOperationAllowed("divide",2,1)).thenReturn(true);
        //act
        float result = calculator.divide(2,1);
        //assert
        assertEquals(2,result);
        verify(logger).log("divide",result);
    }

    @Test
    void divideByZero(){
        //arrange
        when(validator.isOperationAllowed("divide",2,0)).thenReturn(false);
        //act et assert
        assertThrows(ArithmeticException.class,()->calculator.divide(2,0));
//        verify(logger).log("divide",result); on va jamais verfier logger car il ne vas pas executer
    }

    @Test
    void power(){
        // arrange
        when(validator.isOperationAllowed("power",2,1)).thenReturn(true);
        //act
        float result = calculator.power(2,1);
        //assert
        assertEquals(2,result);
        verify(logger).log("power",result);

    }

    @Test
    void modulo() {
        // Arrange
        when(validator.isOperationAllowed("modulo", 10f, 3f)).thenReturn(true);

        // Act
        float result = calculator.modulo(10, 3);

        // Assert
        assertEquals(1, result);
        verify(logger).log("modulo", 1f);
    }

    @Test
    void moduloValidationFailed() {
        // Arrange
        when(validator.isOperationAllowed("modulo", 10f, 0f)).thenReturn(false);

        // Act & Assert
        assertThrows(ArithmeticException.class, () -> calculator.modulo(10, 0));
        verify(logger, never()).log(anyString(), anyFloat());
    }

    @Test
    void absoluteValuePositive() {
        // Arrange
        // Note: absoluteValue doesn't call validator, only logs

        // Act
        float result = calculator.absoluteValue(5f);

        // Assert
        assertEquals(5f, result);
        verify(logger).log("absoluteValue", 5f);
    }

    @Test
    void absoluteValueNegative() {
        // Arrange
        // No validator call needed

        // Act
        float result = calculator.absoluteValue(-5f);

        // Assert
        assertEquals(5f, result);
        verify(logger).log("absoluteValue", 5f);
    }

    @Test
    void absoluteValueZero() {
        // Arrange

        // Act
        float result = calculator.absoluteValue(0f);

        // Assert
        assertEquals(0f, result);
        verify(logger).log("absoluteValue", 0f);
    }

    @Test
    void isEvenTrue() {
        // Act
        boolean result = calculator.isEven(4f);

        // Assert
        assertTrue(result);
    }

    @Test
    void isEvenFalse() {
        // Act
        boolean result = calculator.isEven(5f);

        // Assert
        assertFalse(result);
    }

    @Test
    void isEvenZero() {
        // Act
        boolean result = calculator.isEven(0f);

        // Assert
        assertTrue(result);
    }

    @Test
    void addValidationFailed() {
        // Arrange
        when(validator.isOperationAllowed("add", 2f, 3f)).thenReturn(false);

        // Act & Assert
        assertThrows(ArithmeticException.class, () -> calculator.add(2, 3));
        verify(logger, never()).log(anyString(), anyFloat());
    }

}