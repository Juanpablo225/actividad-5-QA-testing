package Ezra;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Practica5_Dashboard_TimeAtWork {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        try {

            driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

            WebElement txtUsername = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
            txtUsername.sendKeys("Admin");
            driver.findElement(By.name("password")).sendKeys("admin123");
            driver.findElement(By.cssSelector("button[type='submit']")).click();


            System.out.println("Esperando a que cargue el Dashboard...");
            wait.until(ExpectedConditions.urlContains("dashboard"));

            WebElement dashboardHeader = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//h6[text()='Dashboard']")
            ));

            if (dashboardHeader.isDisplayed()) {
                System.out.println(" Módulo Dashboard cargado correctamente.");
            }


            System.out.println("Buscando el icono del reloj en 'Time at Work'...");


            WebElement clockButton = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[i[contains(@class, 'bi-stopwatch')]]")
            ));


            clockButton.click();
            System.out.println("Clic realizado en el icono del reloj.");


            System.out.println("Validando la redirección a la página de registro de tiempo...");


            wait.until(ExpectedConditions.urlContains("attendance"));


            WebElement punchInHeader = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//h6[contains(text(), 'Attendance') or contains(text(), 'Punch In')]")
            ));

            if (punchInHeader.isDisplayed()) {
                System.out.println("PASS: El botón del reloj funcionó correctamente y redirigió a la pantalla de Asistencia.");
            } else {
                System.out.println(" FAIL: No se pudo validar la redirección.");
            }


            Thread.sleep(2000);

        } catch (Exception e) {
            System.out.println(" Error durante la ejecución: " + e.getMessage());
        } finally {
            System.out.println("\nCerrando navegador.");
            driver.quit();
        }
    }
}
