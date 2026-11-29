import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MyPractice {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://www.bing.com");

        Thread.sleep(3000);

        WebElement searchBox = driver.findElement(By.id("sb_form_q"));
        searchBox.sendKeys("Itbootcamp");
        searchBox.sendKeys(Keys.ENTER);

        WebElement clickOnItbootcamp = driver.findElement(By.cssSelector("#b_results > li.b_algo.b_vtl_deeplinks > h2 > a"));
        clickOnItbootcamp.click();

    }
}
