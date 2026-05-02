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
        Recruiment_Page Recruiment = new Recruiment_Page(driver);
        // login
        login.login("Admin", "admin123");




        try { Thread.sleep(6000); } catch (Exception e) {}

        Recruiment.buscar_sin_filtro();

        try { Thread.sleep(5000); } catch (Exception e) {}


        // buscar con la primera opcion
        Recruiment.buscar_con_filtro_job_title("Account Assistant");

        // buscar con la segunda opcion
        Recruiment.buscar_con_filtro_job_title("Automaton Tester");

        //buscar con la tercera opcion
        Recruiment.buscar_con_filtro_job_title("Chief Executive Officer");

        // buscar con la cuarta opcion
        Recruiment.buscar_con_filtro_job_title("Chief Financial Officer");

        //buscar con la quinta opcion
        Recruiment.buscar_con_filtro_job_title("Chief Technical Officer");



      //  driver.quit();
    }
}