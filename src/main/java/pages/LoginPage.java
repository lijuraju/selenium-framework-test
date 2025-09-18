package pages;

import driver.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    private WebDriver driver;

    private By txtboxUserName = By.id("user-name");
    private By txtboxPassword = By.id("password");
    private By btnLogin = By.id("login-button");
    private By titleProductsPage = By.className("product_label");

    public LoginPage(){
        driver = DriverManager.getDriver();
    }

    public void enterUserName(String username){

        driver.findElement(txtboxUserName).sendKeys(username);

    }

    public void enterPassword(String password){

        driver.findElement(txtboxPassword).sendKeys(password);
    }

    public void clickLogin(){
        driver.findElement(btnLogin).click();
    }

    public  boolean isProductPageDisplayed(){

        return driver.findElement(titleProductsPage).isDisplayed();
    }

}
