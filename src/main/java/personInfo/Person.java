package personInfo;

public class Person {


    public int age(int a){


        if(a>100 || a<=0){

            throw new IllegalArgumentException();
        }

        return a;


    }
}
