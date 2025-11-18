import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class AcuraHealth {

        WebDriver driver;

        @BeforeClass
        public void setup() {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
            driver.manage().window().maximize();
        }
    @AfterClass
    public void closeBrowser() {
        driver.quit();
    }

    @Test(priority = 1)
    public void openWebsite() {
        driver.get("https://katalon-demo-cura.herokuapp.com/");
    }
    @Test(priority = 2)
    public void clickMakeAppointment() {
        driver.findElement(By.id("btn-make-appointment")).click();
    }
    @Test(priority = 3)
    public void login() {
        driver.findElement(By.id("txt-username")).sendKeys("John Doe");
        driver.findElement(By.id("txt-password")).sendKeys("ThisIsNotAPassword");
        driver.findElement(By.id("btn-login")).click();
    }
    @Test(priority = 4)
    public void bookAppointment() {
        // facility dropdown
        driver.findElement(By.id("combo_facility"))
                .sendKeys("Tokyo CURA Healthcare Center");

        // CHECKBOX (IMPORTANT FIX)
        driver.findElement(By.id("chk_hospotal_readmission")).click();

        // healthcare program
        driver.findElement(By.id("radio_program_medicaid")).click();

        // date
        driver.findElement(By.id("txt_visit_date")).sendKeys("22/11/2025");

        // comment
        driver.findElement(By.id("txt_comment"))
                .sendKeys("Automation testing beginner script");

        // submit
        driver.findElement(By.id("btn-book-appointment")).click();
    }
}
