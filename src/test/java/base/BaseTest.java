package base;
import org.openqa.selenium.*; import org.openqa.selenium.chrome.*; import io.github.bonigarcia.wdm.WebDriverManager;
import org.testng.annotations.*;
public class BaseTest {
 protected WebDriver driver;
 @BeforeMethod public void setup(){ WebDriverManager.chromedriver().setup(); driver=new ChromeDriver(); driver.manage().window().maximize(); }
 @AfterMethod public void tearDown(){ if(driver!=null) driver.quit(); }
}
