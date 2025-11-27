package screen;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import static config.Setup.PACKAGE_ID;

public class CalcScreen {

    @FindBy(id = PACKAGE_ID + ":id/op_add")
    WebElement btnPlus;
    @FindBy(id = PACKAGE_ID + ":id/op_sub")
    WebElement btnMinus;
    @FindBy(id = PACKAGE_ID + ":id/eq")
    WebElement btnEqual;
    @FindBy(id = PACKAGE_ID + ":id/result_final")
    WebElement txtResult; 
    @FindBy(id = PACKAGE_ID + ":id/clr")
    public WebElement btnClear;
    AndroidDriver driver;

    public CalcScreen(AndroidDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);

    }

    public int doSum(int num1, int num2) {
        driver.findElement(By.id(PACKAGE_ID + ":id/digit_" + num1)).click();

        btnPlus.click();
        driver.findElement(By.id(PACKAGE_ID + ":id/digit_" + num2)).click();
        btnEqual.click();
        return Integer.parseInt(txtResult.getText());

    }
    public int doSub(int num1, int num2)
    {
        driver.findElement(By.id(PACKAGE_ID+":id/digit_"+num1)).click();
        btnMinus.click();
        driver.findElement(By.id(PACKAGE_ID + ":id/digit_" + num2)).click();
        btnEqual.click();
        return Integer.parseInt(txtResult.getText());
    }
}

