import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Task4withAssertions {
    public static void main(String[] args) {

        //Zadatak 4
//Na linku https://practicetestautomation.com/ otici do login stranice,
// uradite log in i dodajte asertacije

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://practicetestautomation.com/");

        WebElement practiceButton = driver.findElement(By.id("menu-item-20"));
        practiceButton.click();

        WebElement testLoginButton = driver.findElement(By.cssSelector("#loop-container > div > article > div.post-content > div:nth-child(2) > div:nth-child(1) > p > a"));
        testLoginButton.click();

        WebElement usernameField = driver.findElement(By.id("username"));
        usernameField.clear();
        usernameField.sendKeys("student");

        WebElement passwordField = driver.findElement(By.id("password"));
        passwordField.clear();
        passwordField.sendKeys("Password123");

        WebElement submitButton = driver.findElement(By.id("submit"));
        submitButton.click();

        //------------------------------------------------------------
        //Asertacije

        String expectedURL = "https://practicetestautomation.com/logged-in-successfully/";
        Assert.assertEquals(driver.getCurrentUrl(), expectedURL);

        // Stampanje NAZIVA TABA
        System.out.println(driver.getTitle());

        Assert.assertEquals(driver.getTitle(), "Logged In Successfully | Practice Test Automation");

        //WebElement loggedInMessage = driver.findElement(By.className("post-title"));
        String actualLoggedInMessage = driver.findElement(By.className("post-title")).getText();
        String expectedLoggedInMessage = "Logged In Successfully";

        // ovo nije dobra praksa da se radi jer ce nam ovaj lokator trebati mozda za nesto drugo
        Assert.assertTrue(driver.findElement(By.linkText("Log out")).isDisplayed());







    }
}
