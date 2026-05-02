package Ezra;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Practica5_Dashboard_QuickLaunch {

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
            System.out.println(" Módulo Dashboard cargado correctamente.");

            String[] quickLaunchTitles = {
                    "Assign Leave",
                    "Leave List",
                    "Timesheets",
                    "Apply Leave",
                    "My Leave",
                    "My Timesheet"
            };

            System.out.println("\n--- INICIANDO INTERACCIÓN CON QUICK LAUNCH ---");

            for (int i = 0; i < quickLaunchTitles.length; i++) {
                String title = quickLaunchTitles[i];
                System.out.println("\n(" + (i + 1) + "/6) Buscando botón: [" + title + "]");



                WebElement quickLaunchBtn = wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[@title='" + title + "']")
                ));
                quickLaunchBtn.click();
                System.out.println("Clic realizado en el botón.");


                wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("dashboard")));
                System.out.println(" PASS: Redirección exitosa desde '" + title + "'.");


                System.out.println("Visualizando pantalla destino...");
                Thread.sleep(3000);


                if (i < quickLaunchTitles.length - 1) {
                    System.out.println("Regresando al Dashboard...");
                    WebElement dashboardMenu = wait.until(ExpectedConditions.elementToBeClickable(
                            By.xpath("//span[text()='Dashboard']")
                    ));
                    dashboardMenu.click();


                    wait.until(ExpectedConditions.urlContains("dashboard"));
                    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@title='Assign Leave']")));
                    Thread.sleep(1000);
                }
            }

            System.out.println("\n🎉 Interacción con los 6 botones finalizada con éxito.");
            Thread.sleep(3000);

        } catch (Exception e) {
            System.out.println(" Error durante la ejecución: " + e.getMessage());
        } finally {
            System.out.println("\nCerrando navegador.");
            driver.quit();
        }
    }
}