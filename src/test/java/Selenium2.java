import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

public class Selenium2 {
    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://www.google.com/");

        JavascriptExecutor js = (JavascriptExecutor) driver;
        //za otvaranje tabova i za skrol na neki element

        js.executeScript("window.open()");
        js.executeScript("window.open()");
        js.executeScript("window.open()");

        driver.navigate().to("https://youtube.com/");

        ArrayList<String> listaTabova = new ArrayList<>(driver.getWindowHandles());

        System.out.println("Lista Tabova:" + listaTabova);

        driver.switchTo().window(listaTabova.get(1));

        driver.navigate().to("https://linkedin.com/");

        driver.switchTo().window(listaTabova.get(2));

        driver.navigate().to("https://joberty.com/");

        driver.switchTo().window(listaTabova.get(3));

        driver.navigate().to("https://google.com/");

        driver.close();
        //zatvara samo trenutni tab

        driver.quit();
        //zatvara celokupni prozor








    }
}
