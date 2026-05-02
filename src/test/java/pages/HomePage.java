package pages; import org.openqa.selenium.*;
public class HomePage{
WebDriver driver; By search=By.id("gh-ac"); By btn=By.id("gh-btn");
public HomePage(WebDriver d){driver=d;}
public void open(String url){driver.get(url);}
public void searchFor(String item){driver.findElement(search).sendKeys(item); driver.findElement(btn).click();}
}
