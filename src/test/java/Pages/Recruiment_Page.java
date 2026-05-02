package Pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Recruiment_Page {

    WebDriver driver;

    By recruitment_btn = By.xpath("//a[.//span[text()='Recruitment']]");
    By searchBtn = By.xpath("");
    By brand = By.cssSelector(".oxd-brand");

    // 🔥 NUEVOS SELECTORES

    // dropdowns (-- Select --)
    By job_title = By.xpath("");
    By vacancy = By.xpath("");
    By hiring_manager = By.xpath("(//div[text()='-- Select --'])[3]");
    By status = By.xpath("(//div[text()='-- Select --'])[4]");

    // autocomplete
    By candidate_name = By.xpath("//input[@placeholder='Type for hints...']");

    // inputs
    By keywords = By.xpath("//input[@placeholder='Enter comma seperated words...']");
    By date_of_application = By.xpath("//input[@placeholder='yyyy-mm-dd']");
    By date_to = By.xpath("(//input[@placeholder='yyyy-mm-dd'])[2]");

    // radio button method application
    By method_application = By.xpath("//div[@role='listbox']");



    public Recruiment_Page(WebDriver driver){
        this.driver = driver;
    }

    public void clicksearch_btn(){
        try { Thread.sleep(2000); } catch (Exception e) {}
        driver.findElement(searchBtn).click();
    }

    public void clickRecruiment_btn(){
        try { Thread.sleep(2000); } catch (Exception e) {}
        driver.findElement(recruitment_btn).click();
    }

    public void clickBrand(){
        try { Thread.sleep(2000); } catch (Exception e) {}
        driver.findElement(brand).click();
    }

    // 🔥 MÉTODOS LISTOS PARA USAR

    public void seleccionar_job_title(){
        try { Thread.sleep(2000); } catch (Exception e) {}
        driver.findElement(job_title).click();
    }

    public void seleccionar_vacanty(){
        try { Thread.sleep(2000); } catch (Exception e) {}
        driver.findElement(vacancy).click();
    }

    public void seleccionar_Hiring_Manager(){
        try { Thread.sleep(2000); } catch (Exception e) {}
        driver.findElement(hiring_manager).click();
    }

    public void seleccionar_status(){
        try { Thread.sleep(2000); } catch (Exception e) {}
        driver.findElement(status).click();
    }

    public void seleccionar_candidate_name(){
        try { Thread.sleep(2000); } catch (Exception e) {}
        driver.findElement(candidate_name).sendKeys("Admin");
    }

    public void seleccionar_keywords(){
        try { Thread.sleep(2000); } catch (Exception e) {}
        driver.findElement(keywords).sendKeys("test");
    }

    public void seleccionar_date_of_application(){
        try { Thread.sleep(2000); } catch (Exception e) {}
        driver.findElement(date_of_application).sendKeys("2024-01-01");
    }

    public void seleccionar_to(){
        try { Thread.sleep(2000); } catch (Exception e) {}
        driver.findElement(date_to).sendKeys("2024-12-31");
    }

    public void seleccionar_method_aplication(){
        try { Thread.sleep(2000); } catch (Exception e) {}
        driver.findElement(method_application).click();
    }

    public void buscar_sin_filtro(){
        try { Thread.sleep(4000); } catch (Exception e) {}
        driver.findElement(recruitment_btn).click();

        try { Thread.sleep(3000); } catch (Exception e) {}
        driver.findElement(searchBtn).click();
    }
}

