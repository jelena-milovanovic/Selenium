import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class Task8b {

    WebDriver driver;

    @BeforeClass
    public void beforeClass() {
        WebDriverManager.chromedriver().setup();

    }

    @BeforeMethod
    public void beforeMethod() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.navigate().to("https://practicetestautomation.com/");
        WebElement practiceButton = driver.findElement(By.id("menu-item-20"));
        practiceButton.click();

        WebElement testLoginPageButton = driver.findElement(By.linkText("Test Login Page"));
        testLoginPageButton.click();
    }

    @Test
    public void userCanLogIn() {
        WebElement usernameField = driver.findElement(By.id("username"));
        WebElement passwordField = driver.findElement(By.id("password"));
        WebElement submitButton = driver.findElement(By.id("submit"));

        String validUsername = "student";
        String validPassword = "Password123";

        usernameField.clear();
        usernameField.sendKeys(validUsername);

        passwordField.clear();
        passwordField.sendKeys(validPassword);

        submitButton.click();

        String expectedURL = "https://practicetestautomation.com/logged-in-successfully/";
        Assert.assertEquals(driver.getCurrentUrl(), expectedURL);

        Assert.assertEquals(driver.getTitle(), "Logged In Successfully | Practice Test Automation");

        String actualLogInMessage = driver.findElement(By.className("post-title")).getText();
        String expectedLogInMessage = "Logged In Successfully";
        Assert.assertEquals(actualLogInMessage, expectedLogInMessage);

        Assert.assertTrue(driver.findElement(By.linkText("Log out")).isDisplayed());

        WebElement message = driver.findElement(By.cssSelector(".has-text-align-center.wp-block-paragraph"));
        Assert.assertEquals(message.getText(), "Congratulations "+validUsername+". You successfully logged in!");
    }

    @Test(priority = 2)
    public void userCanLogOut(){
        // userCanLogIn();- precica za prethodnu test metodu
        WebElement usernameField = driver.findElement(By.id("username"));
        WebElement passwordField = driver.findElement(By.id("password"));
        WebElement submitButton = driver.findElement(By.id("submit"));

        String validUsername = "student";
        String validPassword = "Password123";

        usernameField.clear();
        usernameField.sendKeys(validUsername);

        passwordField.clear();
        passwordField.sendKeys(validPassword);

        submitButton.click();

        //-----------------------------------------
        WebElement logOutButton = driver.findElement(By.linkText("Log out"));
        logOutButton.click();
        WebElement logInForm = driver.findElement(By.id("login"));
        Assert.assertTrue(logInForm.isDisplayed());
        submitButton = driver.findElement(By.id("submit"));
        Assert.assertTrue(submitButton.isDisplayed());





    }

    @AfterMethod
    public void afterMethod() {
        //driver.quit();
        driver.manage().deleteAllCookies();
        driver.quit();
    }

    @AfterClass
    public void afterClass() {

    }

    // Kada pustimo sve odjednom nece, zato sto moramo da obratimo paznju na redosled anotacija,
    // u ovom slucaju u after method je driver quit i on ne moze da nastavi sa anotacijama dalje

    // Najbolje je testove raditi u razlicitim browserima kada su u jednoj klasi da jedan test
    // ne bi mogao da utice na drugi

    //driver = new ChromeDriver(); ovo je korak  koji otvara novi browser, ako hocete
    // da se svaki test otvara u posebnom browseru taj korak moramoda smestimo u before method



}