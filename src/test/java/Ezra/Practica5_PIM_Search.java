package Ezra;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Practica5_PIM_Search {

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


            System.out.println("\n--- INICIANDO BÚSQUEDA 1: POR NOMBRE ---");
            WebElement employeeNameInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//label[text()='Employee Name']/parent::div/following-sibling::div//input")
            ));

            System.out.println("Ingresando nombre: Juan Perez Lopez");
            employeeNameInput.sendKeys("Juan Perez Lopez");

            WebElement btnSearch = driver.findElement(By.xpath("//button[@type='submit']"));
            btnSearch.click();


            Thread.sleep(2000);
            WebElement tableRecordName = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//div[contains(text(), 'Juan')]")
            ));

            if (tableRecordName.isDisplayed()) {
                System.out.println(" PASS (Búsqueda 1): El empleado 'Juan' fue encontrado.");
            } else {
                System.out.println(" FAIL (Búsqueda 1): No se visualiza el registro buscado.");
            }


            System.out.println("\nEsperando 3 segundos antes de la siguiente búsqueda...");
            Thread.sleep(3000);

            System.out.println("Limpiando el formulario de búsqueda...");
            WebElement btnReset = driver.findElement(By.xpath("//button[@type='reset']"));
            btnReset.click();
            Thread.sleep(1500);


            System.out.println("\n--- INICIANDO BÚSQUEDA 2: POR ID ---");
            WebElement employeeIdInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//label[text()='Employee Id']/parent::div/following-sibling::div/input")
            ));

            System.out.println("Ingresando el Employee ID: 0312");
            employeeIdInput.sendKeys("0312");


            btnSearch = driver.findElement(By.xpath("//button[@type='submit']"));
            btnSearch.click();


            Thread.sleep(2000);
            WebElement tableRecordId = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//div[contains(text(), '0312')]")
            ));

            if (tableRecordId.isDisplayed()) {
                System.out.println(" PASS (Búsqueda 2): El empleado con ID '0312' fue encontrado.");
            } else {
                System.out.println(" FAIL (Búsqueda 2): No se visualiza el ID buscado.");
            }

            System.out.println("\nTodas las pruebas finalizaron correctamente.");
            Thread.sleep(3000);

        } catch (Exception e) {
            System.out.println(" Error durante la ejecución: " + e.getMessage());
        } finally {
            System.out.println("\nCerrando navegador.");
            driver.quit();
        }
    }
}