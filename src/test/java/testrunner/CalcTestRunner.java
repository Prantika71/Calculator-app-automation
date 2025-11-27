package testrunner;

import config.Setup;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import screen.CalcScreen;

public class CalcTestRunner extends Setup {
    CalcScreen screen;
    @BeforeClass
    public void initScreenObj(){
        screen=new CalcScreen(driver);
    }
    @Test(priority = 1, description = "Sum of 2 numbers")
    public void doSum(){
        int res= screen.doSum(8,7);
        System.out.println(res);
        Assert.assertEquals(res,15);
    }
    @Test(priority = 2, description = "Subtraction of 2 numbers")
    public void doSub(){
        int res= screen.doSub(9,2);
        System.out.println(res);
        Assert.assertEquals(res,7);
    }
    @AfterMethod
    public void clearScreen(){
        screen.btnClear.click();
    }
}