package Pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage {
	static WebDriver driver;
	public HomePage(WebDriver driver) {
		this.driver=driver;
	}
	private By loginClose=By.xpath("//*[@data-cy='closeModal']");
	private By cab=By.xpath("//*[@href='https://www.makemytrip.com/cabs/']");
	private By from=By.xpath("//label[@for='fromCity']");
	//private By fromSel=By.xpath("//*[@class='sr_city blackText' and contains(text(),'Delhi')]");
	private By to=By.xpath("//*[@title='To']");
	private By toSel=By.xpath("//*[@class='sr_city blackText' and contains(text(),'Manali')]");
	//private By mont=By.xpath("//div[contains(text(),'2025')]");
	//private List<WebElement> month=driver.findElements(By.xpath("//div[contains(text(),'2025')]"));
	private By depaturetime=By.xpath("//p[@data-cy='departureDate']");
	private By next=By.xpath("//*[@aria-label='Next Month']");
	private By hour=By.xpath("//*[@class='selectedTime']");
	private By Apply=By.className("applyBtnText");
	private By search=By.xpath("//*[@data-cy='OutstationOneWayWidget_64']");
	
	public void closeLogin() {
		driver.findElement(loginClose).click();
	}
	public void cabSelect() {	
		driver.findElement(cab).click();
	}
	public void fromValue(String fromValue) {
		WebElement fromEle=driver.findElement(from);
		fromEle.click();
		driver.findElement(By.xpath("//*[@class='sr_city blackText' and contains(text(),'"+fromValue+"')]")).click();
	}
	public void toValue(String toValue) {
		//WebElement toEle=driver.findElement(to);
		driver.findElement(to).sendKeys(toValue);
		driver.findElement(By.xpath("//*[@class='sr_city blackText' and contains(text(),'"+toValue+"')]")).click();
	}

	public void selectMonth(String monthText, String dateText, String year) {
	    // Click to open the date picker
	    driver.findElement(depaturetime).click();

	    boolean monthFound = false;
	    while(!monthFound) {
	    	List<WebElement> dates= driver.findElements(By.xpath("//div[@class='DayPicker-Day' and contains(text(),"+dateText+")]"));
	    	for(WebElement date:dates) {
	    		String ariaLabelValue = date.getAttribute("aria-label");
	    		if(ariaLabelValue.contains(monthText.substring(0,3)+" "+dateText+" "+year))
	    		{
	    			System.out.println("Aria-label value: " + ariaLabelValue);
	    			date.click();
	    			monthFound=true;
	    			break;
	    		}
	    	}
	    	if(monthFound==false) {
	    	WebElement nextMonth = driver.findElement(next);
            nextMonth.click();
	    	}
	    }
      }
	
	
	public void setTime(String selectHour,String selectMinute,String selectMeridian) {
		driver.findElement(hour).click();
		List<WebElement>Hours=driver.findElements(By.xpath("//li[@class='hrSlotItemParent']"));
		for(WebElement hours:Hours) {
			if(hours.getText().equals(selectHour)) {
				hours.click();
			}
		}
		List<WebElement>Minutes=driver.findElements(By.xpath("//li[@class='minSlotItemParent']"));
		for(WebElement minute:Minutes) {
			if(minute.getText().equals(selectMinute)) {
				minute.click();
			}
		}
		List<WebElement>Meridians=driver.findElements(By.xpath("//li[@data-cy='MeridianSlots_82']"));
		for(WebElement meridian:Meridians) {
			if(meridian.getText().equals(selectMeridian)) {
				meridian.click();
			}
			
		}
		driver.findElement(Apply).click();	
	}
	public void SearchCab() {
		driver.findElement(search).click();
	}
	
	
}