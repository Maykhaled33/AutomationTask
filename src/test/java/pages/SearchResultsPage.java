package pages; import org.openqa.selenium.*; import java.util.*;
public class SearchResultsPage{
WebDriver driver; By items=By.cssSelector("li.s-item"); By manual=By.xpath("//*[text()='Manual']");
public SearchResultsPage(WebDriver d){driver=d;}
public int count(){ return driver.findElements(items).size(); }
public void chooseManual(){ List<WebElement> e=driver.findElements(manual); if(!e.isEmpty()) e.get(0).click(); }
}
