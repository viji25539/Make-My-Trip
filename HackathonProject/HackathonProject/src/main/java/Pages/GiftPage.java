package Pages;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Set;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class GiftPage {
	static WebDriver driver;
	
	public GiftPage(WebDriver driver) {
		this.driver=driver;
	}
	private By flightBtn=By.xpath("//*[@class='chNavIcon appendBottom2 chSprite chFlights inactive']");
	private By giftBtn=By.xpath("//*[@data-cy='tertiaryRowItem_Gift Cards']");
	private By giftCardBtn=By.xpath("//*[@src='https://promos.makemytrip.com/appfest/2x/Envelope-12012023.png']");
	private By sendName=By.xpath("//*[@name='senderName']");
	private By sendNum=By.xpath("//*[@name='senderMobileNo']");
	private By sendEmail=By.xpath("//*[@name='senderEmailId']");
	private By buyNow=By.xpath("//*[@data-cy='BookingDetails_440']");
	private By error=By.xpath("//*[@class='red-text font11 append-top5' and contains(text(),'Email')]");
	
	public void giftClick() {
		driver.findElement(flightBtn).click();
		driver.findElement(giftBtn).click();
		
		}
	public void windowHandle() {
		String ogWindow=driver.getWindowHandle();
		Set<String> windows=driver.getWindowHandles();
			for(String window:windows) {
				if(!window.equals(ogWindow)) {
					driver.switchTo().window(window);
				}
			}
	}
	public void enterValues(String name,String num,String email) {
		driver.findElement(giftCardBtn).click();
		driver.findElement(By.xpath("//*[@alt='E-Gift Card']")).click();
		WebElement element = driver.findElement(By.xpath("//h2[@class='heading-text lato-black append-bottom20' and contains(text(),'Purchase Details ')]"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", element);
		driver.findElement(sendName).sendKeys(name);
		driver.findElement(sendNum).sendKeys(num);
		driver.findElement(sendEmail).sendKeys(email);
		driver.findElement(buyNow).click();
	}
	public String getErrorMsg() {
		String messagegot=driver.findElement(error).getText();
		System.out.println(messagegot);
		return messagegot;
}
	}
	

