package Tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import Pages.Login_page;
import Pages.Recruiment_Page;

public class Test_Recruiment {

    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.get("https://opensource-demo.orangehrmlive.com/");

        Login_page login = new Login_page(driver);

        // login
        login.login("Admin", "admin123");


        Recruiment_Page Recruiment = new Recruiment_Page(driver);

        try { Thread.sleep(6000); } catch (Exception e) {}

        Recruiment.buscar_sin_filtro();

        try { Thread.sleep(5000); } catch (Exception e) {}

        driver.quit();
    }
}