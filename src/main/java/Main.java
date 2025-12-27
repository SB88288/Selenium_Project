import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import static TestNg.ShopCart.ShopCart.Login;

void main(String[] args) {
    WebDriver driver = new ChromeDriver();
    driver.manage().window().maximize();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    driver.get("https://rahulshettyacademy.com/client/#/auth/login");
    String email = "sb882888@gmail.com";
    String password = "Sb@12345";
    String productName = "ZARA COAT 3";
    Login(email,password,productName,driver);
}
