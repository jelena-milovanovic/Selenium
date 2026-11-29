import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.util.ArrayList;

public class Selenium4Assertions {
    public static void main(String[] args) throws InterruptedException {

//Zadatak 3
//Otvoriti bing pretrazivac, pretrazite 'Wikipedia'
//otvorite wikipedia stranicu i na njoj uradite pretragu 'Nikola Tesla'

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://www.bing.com/");

        Thread.sleep(3000);

        WebElement searchBoxBing = driver.findElement(By.id("sb_form_q"));
        searchBoxBing.clear();
        searchBoxBing.sendKeys("Wikipedia");
        searchBoxBing.sendKeys(Keys.ENTER);

        WebElement wikipediaClick = driver.findElement(By.cssSelector("#b_results > li.b_algo.b_vtl_deeplinks > h2 > a"));
        wikipediaClick.click();

        ArrayList<String> listaTabova = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(listaTabova.get(1));

        Thread.sleep(3000);

        WebElement searchBoxWikipedia = driver.findElement(By.id("searchInput"));
        searchBoxWikipedia.clear();
        searchBoxWikipedia.sendKeys("Nikola Tesla");

        WebElement searchLupa = driver.findElement(By.cssSelector(".pure-button.pure-button-primary-progressive"));
        searchLupa.click();

        //-----------------------------------------------------------

        Thread.sleep(3000);

        String actualURL = driver.getCurrentUrl();
        String expectedURL = "https://en.wikipedia.org/wiki/Nikola_Tesla";

        Assert.assertEquals(actualURL,expectedURL);

        String actualTitle = driver.getTitle();
        String expectedTitle = "Nikola Tesla - Wikipedia";
        Assert.assertEquals(actualTitle, expectedTitle);

        WebElement pageHeading = driver.findElement(By.id("firstHeading"));
        String actualHeading = pageHeading.getText();
        String expectedHeading = "Nikola Tesla";
        Assert.assertEquals(actualHeading, expectedHeading);





    }
}
