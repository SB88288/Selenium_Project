package ShopCart.TestCases;

import ShopCart.Submit.SubmitPage;
import ShopCartPOM.CartPage;
import ShopCartPOM.ProductPage;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class ErrorPage extends SubmitPage {
    @Test(groups = "ErrorHandaling")
    public void getError(){
        String productName = "ZARA COAT 3";
        String Email = "sb88288@gmail.com";
        String Password = "Sb@1245";
        String country="ind";
        ProductPage pro=log.login(Email,Password);
        Assert.assertEquals("Incorrect email  password.",log.getErrorMessage());
        driver.close();
    }
    @Test(groups="ProductErrorHandaling")
    public void getProductError() throws InterruptedException {
        String productName = "ZARA COAT 3";
        String Email = "sb882888@gmail.com";
        String Password = "Sb@12345";
        String country="ind";
        ProductPage pro=log.login(Email,Password);
        List<WebElement> products=pro.Products();
        pro.getclick(productName);
        CartPage cart=pro.GotoCartButton();
        Boolean list=cart.VerifyProduct(productName);
        Assert.assertTrue(list);
        driver.close();
    }
}
