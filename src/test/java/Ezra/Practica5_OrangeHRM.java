package Ezra;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Practica5_OrangeHRM {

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


            System.out.println("Navegando al módulo PIM...");
            WebElement pimMenu = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='PIM']")));
            pimMenu.click();


            WebElement btnAdd = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(.,'Add')]")));
            btnAdd.click();
            System.out.println("Accediendo al formulario 'Add Employee'...");


            WebElement firstName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("firstName")));

            System.out.println("Llenando datos del nuevo empleado...");
            firstName.sendKeys("Juan");
            driver.findElement(By.name("middleName")).sendKeys("Perez");
            driver.findElement(By.name("lastName")).sendKeys("Lopez");


            WebElement empIdInput = driver.findElement(By.xpath("//label[text()='Employee Id']/parent::div/following-sibling::div/input"));
            empIdInput.clear();
            empIdInput.sendKeys("998877");


            WebElement btnSave = driver.findElement(By.xpath("//button[@type='submit']"));
            btnSave.click();
            System.out.println("Clic en el botón Save.");


            wait.until(ExpectedConditions.urlContains("viewPersonalDetails"));

            if (driver.getCurrentUrl().contains("viewPersonalDetails")) {
                System.out.println(" PASS: El empleado fue guardado exitosamente y redirigido al perfil.");
            } else {
                System.out.println(" FAIL: No se detectó la redirección tras guardar.");
            }


            System.out.println("\nValidando acceso al Dashboard...");
            driver.findElement(By.xpath("//span[text()='Dashboard']")).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[text()='Dashboard']")));
            System.out.println(" PASS: Módulo Dashboard cargado correctamente.");

        } catch (Exception e) {
            System.out.println(" Error durante la ejecución: " + e.getMessage());
        } finally {
            System.out.println("\nCerrando navegador.");
            driver.quit();
        }
    }
}