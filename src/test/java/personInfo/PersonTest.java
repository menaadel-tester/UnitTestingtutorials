package personInfo;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.testng.Assert.*;




@Test
public class PersonTest {


    Person person = new Person();


    public void testValidAge(){


        //Arrange
        int expectedResult = 18;

        //Act

        int actualResult = person.age(18);

        // Assert

        Assert.assertEquals(actualResult,expectedResult);
        System.out.println(actualResult);
    }

    @Test

    public void testInvalidMaxAge(){

        assertThrows(IllegalArgumentException.class,()-> person.age(101));
    }


    @Test

    public void testInvalidNegativeNumber(){

        assertThrows(IllegalArgumentException.class,()->person.age(-1));
    }

    @Test

    public void testInvalidZeroNumber(){

        assertThrows(IllegalArgumentException.class,()->person.age(0));
    }

    @Test(dataProvider = "provideInvalidData")

    public void testInvalidValues(int age){

        assertThrows(IllegalArgumentException.class,()-> person.age(age));


    }

    @DataProvider
    public Object[] provideInvalidData(){

        return new Object[] {-1, 0, 101};

    }

}