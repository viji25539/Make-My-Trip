package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SearchResult {
	static WebDriver driver;
	public SearchResult(WebDriver driver) {
		this.driver=driver;
	}
	private By adClose=By.xpath("//div[@class='modal_outerCloseIconWrapper__Yn4Ow']");
    //private By CarType=By.xpath("//*[@class='filterSection_title__vHRpx' and contains(text(),'SEDAN')]");
    private By lowCharge=By.xpath("//div[@class='cabDetailsCard_cabPrice__bGVrp']/div/div[2]");
    public void closeAd() {
    	try {
    	driver.findElement(adClose).click();
    	}
    	catch(Exception e) {
    		System.out.println("elementnotfound");
    	}
    }
    public void carType(String cartype) {
    	WebElement selectedCar=driver.findElement(By.xpath("//*[@class='filterSection_title__vHRpx' and contains(text(),'"+cartype+"')]"));
    	selectedCar.click();
    	
    }
    public void displayLowestCharge() {
    	String suvcost=driver.findElement(lowCharge).getText();
    	System.out.println("Lowest SUV Charge is :"+ suvcost);
    	
    }
}
