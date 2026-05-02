package Ezra;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Practica5_PIM_EmploymentStatus {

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


            System.out.println("Navegando al módulo PIM - Employee List...");
            WebElement pimMenu = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='PIM']")));
            pimMenu.click();


            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h5[text()='Employee Information']")));


            String[] employmentStatuses = {
                    "Freelance",
                    "Full-Time Contract",
                    "Full-Time Permanent",
                    "Full-Time Probation",
                    "Part-Time Contract",
                    "Part-Time Internship"
            };

            System.out.println("\n--- INICIANDO BÚSQUEDA POR EMPLOYMENT STATUS ---");


            for (String status : employmentStatuses) {

                System.out.println("\nBuscando empleados con estatus: [" + status + "]");


                WebElement btnReset = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='reset']")));
                btnReset.click();
                Thread.sleep(1000);


                WebElement dropdownStatus = wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//label[text()='Employment Status']/parent::div/following-sibling::div//i")
                ));
                dropdownStatus.click();


                WebElement optionToSelect = wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//div[@role='listbox']//span[text()='" + status + "']")
                ));
                optionToSelect.click();


                WebElement btnSearch = driver.findElement(By.xpath("//button[@type='submit']"));
                btnSearch.click();


                Thread.sleep(2000);


                boolean recordsFound = driver.findElements(By.xpath("//div[@class='oxd-table-body']//div[@class='oxd-table-card']")).size() > 0;

                if (recordsFound) {
                    System.out.println(" PASS: Se encontraron resultados para el estatus '" + status + "'.");
                } else {
                    System.out.println("⚠ INFO: La búsqueda se completó, pero no hay empleados registrados bajo el estatus '" + status + "'.");
                }


                System.out.println("Esperando 2 segundos para visualizar antes de la siguiente búsqueda...");
                Thread.sleep(2000);
            }

            System.out.println("\n Todas las pruebas de Employment Status finalizaron correctamente.");
            Thread.sleep(3000); // Pausa final

        } catch (Exception e) {
            System.out.println(" Error durante la ejecución: " + e.getMessage());
        } finally {
            System.out.println("\nCerrando navegador.");
            driver.quit();
        }
    }
}
