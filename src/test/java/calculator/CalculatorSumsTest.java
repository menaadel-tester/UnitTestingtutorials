package calculator;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class CalculatorSumsTest {


    CalculatorSums calculatorSums = new CalculatorSums();



    @Test

    public void testAddTwoPositiveDigits(){

        int expectedResult = 50 ;

        int actualResult = calculatorSums.Calculator(5,45);

        Assert.assertEquals(expectedResult,actualResult);
        System.out.println(actualResult);

    }

    @Test(dataProvider = "provideInvalidData")

    public void testAddinvalidNumber(int x , int y ){


        assertThrows(IllegalArgumentException.class, ()-> calculatorSums.Calculator(x,y));
    }


    @DataProvider

    public Object[][] provideInvalidData(){

        return new Object[][]{


                {0, 1},      // Test case 1: first number is 0 (not positive)
                {-1, 5},     // Test case 2: first number is negative
                {5, -1},     // Test case 3: second number is negative
                {-5, -3},    // Test case 4: both negative
                {0, 0}       // Test case 5: both zero


        };
    }



}