package sumprogram;

import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class SumProgramTest {


    SumProgram sumProgram = new SumProgram();

    @Test

    // Test case 1

    public void testSumValidTwoNumbers(){


        int expectedResult = 20;

        int actualResult = sumProgram.addTwoNumbers(10,10);

        assertEquals(actualResult,expectedResult);

        System.out.println(actualResult);


    }

    // Test Case 2

    @Test

    public void testSumInvalidPositiveNumbers(){

        assertThrows(IllegalArgumentException.class,()-> sumProgram.addTwoNumbers(1001,0));
    }


    // Test Case 3


    @Test

    public void testSumZeroNumber(){

        assertThrows(IllegalArgumentException.class, ()-> sumProgram.addTwoNumbers(0,30));
    }


    // Test Case 4


    @Test

    public void testSumNegativeNumber(){

        assertThrows(IllegalArgumentException.class, ()->sumProgram.addTwoNumbers(-1,70));
    }



}