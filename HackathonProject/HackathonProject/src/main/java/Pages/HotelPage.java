package Pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HotelPage {
	
	static WebDriver driver;
	
	public HotelPage(WebDriver driver) {
		this.driver=driver;
	}
	private By hotelBtn=By.xpath("//*[@class='chNavIcon appendBottom2 chSprite chHotels inactive']");
	private By adultListLc=By.xpath("//*[@data-cy='GuestSelect$$_323']");
	private By villas=By.xpath("//*[@class=\"chNavIcon appendBottom2 chSprite chHomestays inactive\"]");
	
	public void clickHotelBtn() {
		driver.findElement(villas).click();
		driver.findElement(hotelBtn).click();
	}
	public void getAdultList(){
		
		driver.findElement(By.id("guest")).click();
		driver.findElement(By.xpath("//*[@data-cy='GuestSelect$$_324']")).click();
		List<WebElement> adultList=driver.findElements(adultListLc);
		for(WebElement adult:adultList) {
			System.out.println("The list value "+adult.getText());
		}
	}
	
}
