package calculator;

public class CalculatorSums {


    public int Calculator(int x , int y){

        int sum  = x + y ;


        if(x <= 0 || y<=0 ){

            throw new IllegalArgumentException("The two digit number should be positive Numbers ");


        }


        return sum ;



    }
}
