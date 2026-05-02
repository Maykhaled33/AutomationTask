package tests;
import base.BaseTest; import pages.*; import utils.JsonReader;
import org.testng.Assert; import org.testng.annotations.Test;
public class EbayTest extends BaseTest{
@Test
public void ebayFlow(){
HomePage h=new HomePage(driver); SearchResultsPage r=new SearchResultsPage(driver);
h.open(JsonReader.get("url"));
Assert.assertTrue(driver.getTitle().toLowerCase().contains("ebay"));
h.searchFor(JsonReader.get("searchItem"));
Assert.assertTrue(r.count()>0);
System.out.println("Results Count = "+r.count());
r.chooseManual();
}
}
