package sumprogram;

public class SumProgram {


    public int addTwoNumbers(int x , int y){


        if(x > 1000 || y >1000 || x <=0 || y <=0){

            throw new IllegalArgumentException("Invalid Number");
        }


        return x+y;
    }
}
