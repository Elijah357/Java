package calculator;

import org.junit.Assert;
import org.junit.Test;
import org.mockito.Mockito;

public class CalculatorTest {


    @Test
    public void addTest(){
        Calculator calculator = new Calculator();
        int result = calculator.add(5,5);
        Assert.assertEquals(result,10);
    }

    @Test
    public void subTest(){
        Calculator calculator = new Calculator();
        int result = calculator.sub(5,5);
        Assert.assertEquals(result,0);
    }

    @Test
    public void divisionTest(){
        Calculator calculator = new Calculator();
        Mockito.when(calculator.divison(25,5));
        int result = calculator.divison(25,5);
        Assert.assertEquals(result,5);
    }

}
