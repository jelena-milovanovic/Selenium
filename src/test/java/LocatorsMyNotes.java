import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsMyNotes {
    public static void main(String[] args) throws InterruptedException {


        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://www.bing.com/");

        Thread.sleep(3000);

        //driver.findElement(By.xpath("/html/body/div[1]/div/form/div[2]/div[1]/textarea")).sendKeys("ITBootcamp");
        //driver.findElement(By.xpath("/html/body/div[1]/div/form/div[2]/div[1]/textarea")).sendKeys(Keys.ENTER);

        WebElement searchBox = driver.findElement(By.xpath("/html/body/div[1]/div/form/div[2]/div[1]/textarea"));
        searchBox.sendKeys("ITBootcamp");
        searchBox.sendKeys(Keys.ENTER);

        //-------------------------------------------------

        // LOKATORI ILI SELEKTORI

        //ID, Name, Class, CSS, Link text, Tag name, Relative xpath, Absolute xpath

        // ID je prvi po prioritetu jer je najstabilniji i jedinstven element
        WebElement lokatorPoId = driver.findElement(By.id("b-results"));
        lokatorPoId.click();

        // Name je drugi po prioritetu ali nije nuzno jedinstaveni element
        WebElement lokatorPoName = driver.findElement(By.name("vrednost lokatora"));
        lokatorPoName.click();

        // Class- cesto nije jedinstven element ali moze se koristiti u listi
        WebElement lokatorPoClassName = driver.findElement(By.className("b_algo"));
        lokatorPoClassName.click();

        // CSS selektor- to je ustvari klasa ali sa razmakom, gde se umesto razmaka stavljaju tacke i ide tacka na pocetku
        WebElement lokatorPoCSSselektor = driver.findElement(By.cssSelector(".b_msg.b_canvas.b_hide"));
        lokatorPoCSSselektor.click();

        // CSS selektor- to je ustvari klasa ali sa razmakom, gde se umesto razmaka stavljaju tacke i ide tacka na pocetku
        WebElement lokatorPoCSSSelektor = driver.findElement(By.cssSelector("textarea[type='search']"));
        //WebElement lokatorPoCSSSelektor = driver.findElement(By.cssSelector("tag[atribut='vrednost atributa']"));

        // Link text mora dabude a tag, morada bude href i mora da ima neki text

        WebElement lokatorPoLinkText = driver.findElement(By.linkText("ITBootcamp - Besplatna IT prekvalifikacija - Free IT Bootcamp in ..."));

        //Tag name
        WebElement lokatorPoTagu = driver.findElement(By.tagName("button"));

        // Relative xpath
        WebElement lokatorPoRelativeXpath = driver.findElement(By.xpath("//*[@id=\"b_results\"]/li[8]"));
        WebElement lokatorPoSkracenomXpath = driver.findElement(By.xpath("//div[1]/textarea"));

        //Absolute xpath
        WebElement lokatorPoAbsoluteXpath = driver.findElement(By.xpath("/html/body/div[1]/div/form/div[2]/div[1]/textarea"));



    }
}
