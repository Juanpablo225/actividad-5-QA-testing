package Ezra;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Practica5_PIM_Include {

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


            String[] includeOptions = {
                    "Current Employees Only",
                    "Current and Past Employees",
                    "Past Employees Only"
            };

            System.out.println("\n--- INICIANDO BÚSQUEDA POR FILTRO 'INCLUDE' ---");


            for (String option : includeOptions) {

                System.out.println("\nBuscando con el filtro Include: [" + option + "]");


                WebElement btnReset = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='reset']")));
                btnReset.click();
                Thread.sleep(1000);


                WebElement dropdownInclude = wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//label[text()='Include']/parent::div/following-sibling::div//i")
                ));
                dropdownInclude.click();


                WebElement optionToSelect = wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//div[@role='listbox']//span[text()='" + option + "']")
                ));
                optionToSelect.click();


                WebElement btnSearch = driver.findElement(By.xpath("//button[@type='submit']"));
                btnSearch.click();


                Thread.sleep(2000);


                boolean recordsFound = driver.findElements(By.xpath("//div[@class='oxd-table-body']//div[@class='oxd-table-card']")).size() > 0;

                if (recordsFound) {
                    System.out.println(" PASS: Se encontraron resultados para el filtro '" + option + "'.");
                } else {
                    System.out.println(" INFO: La búsqueda se completó correctamente, pero no hay empleados bajo el filtro '" + option + "'.");
                }


                System.out.println("Esperando 2 segundos para visualizar antes de la siguiente búsqueda...");
                Thread.sleep(2000);
            }

            System.out.println("\n Todas las pruebas del filtro 'Include' finalizaron correctamente.");
            Thread.sleep(3000);

        } catch (Exception e) {
            System.out.println(" Error durante la ejecución: " + e.getMessage());
        } finally {
            System.out.println("\nCerrando navegador.");
            driver.quit();
        }
    }
}
