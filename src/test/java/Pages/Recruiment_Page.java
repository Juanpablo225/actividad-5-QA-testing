package Pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Recruiment_Page {

    WebDriver driver;

    By recruitment_btn = By.xpath("//a[.//span[text()='Recruitment']]");
    By searchBtn = By.cssSelector("button[type='submit']");
    By brand = By.cssSelector(".oxd-brand");
    By dropdownjob = By.xpath("(//div[text()='-- Select --'])[1]");

    By opcionjob = By.xpath("//span[text()='Automaton Tester']");


    //  NUEVOS SELECTORES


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



    //  MÉTODOS LISTOS PARA USAR


    public void buscar_sin_filtro(){
        try { Thread.sleep(4000); } catch (Exception e) {}
        driver.findElement(recruitment_btn).click();



        try { Thread.sleep(3000); } catch (Exception e) {}
        driver.findElement(searchBtn).click();
    }

    public void buscar_con_filtro_job_title(String opcion){

        try { Thread.sleep(4000); } catch (Exception e) {}

        // entrar a Recruitment
        driver.findElement(recruitment_btn).click();

        try { Thread.sleep(3000); } catch (Exception e) {}

        // abrir dropdown
        driver.findElement(By.xpath("(//div[text()='-- Select --'])[1]")).click();

        try { Thread.sleep(2000); } catch (Exception e) {}

        // seleccionar opción dinámica (span)
        driver.findElement(By.xpath("//span[text()='" + opcion + "']")).click();

        try { Thread.sleep(2000); } catch (Exception e) {}

        // buscar
        driver.findElement(searchBtn).click();
    }

}




