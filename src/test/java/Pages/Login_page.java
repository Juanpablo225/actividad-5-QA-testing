package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Login_page {

    WebDriver driver;

    // los selectores a los correctos
    By username = By.name("username");
    By password = By.name("password");
    By login_btn = By.cssSelector("button[type='submit']");

    public Login_page(WebDriver driver) {
        this.driver = driver;
    }

    public void enter_username(String usernameval){
        try { Thread.sleep(2000); } catch (Exception e) {}
        driver.findElement(username).sendKeys(usernameval);
    }

    public void enterpassword(String passwordval){
        try { Thread.sleep(2000); } catch (Exception e) {}
        driver.findElement(password).sendKeys(passwordval);
    }

    public void clickLogin_btn(){
        try { Thread.sleep(2000); } catch (Exception e) {}
        driver.findElement(login_btn).click();
    }

    public void login(String usernameval, String passwordval){
        this.enter_username(usernameval);
        this.enterpassword(passwordval);
        this.clickLogin_btn();
    }
}

