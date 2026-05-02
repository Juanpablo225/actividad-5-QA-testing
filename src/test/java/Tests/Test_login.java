package Tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import Pages.Login_page;

public class Test_login {

  public static void main(String[] args) {

    WebDriverManager.chromedriver().setup();
    WebDriver driver = new ChromeDriver();

    //  ESTA LÍNEA ES LA QUE TE FALTABA
    driver.get("https://opensource-demo.orangehrmlive.com/");

    Login_page login = new Login_page(driver);

// usuario y contrasena mal
    login.login("admin", "admin1234");

// usuario bien contrasena mal
    login.login("Admin", "admin1234");

// usuario mal contrasena bien
    login.login("admin", "admin123");

// usiario bien, contrasena bien
    login.login("Admin", "admin123");


    // Version mejorada para una sola linea
   // login.login("Admin", "admin123");


  //  login.enter_username("Admin");
    //login.enterpassword("admin123");
    //login.clickLogin_btn();

    try { Thread.sleep(5000); } catch (Exception e) {}

    driver.quit();
  }
}