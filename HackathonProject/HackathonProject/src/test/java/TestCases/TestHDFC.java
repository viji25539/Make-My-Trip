package TestCases;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Pages.GiftPage;
import Pages.HomePage;
import Pages.HotelPage;
import Pages.SearchResult;
import Utils.DriverUtil;
import Utils.ExcelUtil;
public class TestHDFC {
	static WebDriver driver;
	static Properties prop;
	static HomePage hp;
	static SearchResult sr;
	static HotelPage htp;
	static GiftPage gp;
	static ExcelUtil eu;
	@BeforeClass
	public void setup() throws IOException {
		FileInputStream fis=new FileInputStream("src/test/resources/config.properties");
		prop=new Properties();
		prop.load(fis);
		driver=DriverUtil.getDriver(prop.getProperty("browser"));
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.navigate().to(prop.getProperty("baseurl"));
		hp=new HomePage(driver);
		sr=new SearchResult(driver);
		htp=new HotelPage(driver);
		gp=new GiftPage(driver);
		eu=new ExcelUtil();
		}
	
	@Test
	public void test() throws IOException {
		hp.closeLogin();
		hp.cabSelect();
		hp.fromValue(prop.getProperty("from"));
		hp.toValue(prop.getProperty("to"));
		hp.selectMonth(prop.getProperty("month"),prop.getProperty("date"),prop.getProperty("year"));
	    hp.setTime(prop.getProperty("Hour"),prop.getProperty("Minute"),prop.getProperty("Meridian"));
	    hp.SearchCab();
	    sr.closeAd();
	    sr.carType(prop.getProperty("cartype"));
	    sr.displayLowestCharge();
	    htp.clickHotelBtn();
	    htp.getAdultList();
	    gp.giftClick();
	    gp.windowHandle();
	    gp.enterValues(prop.getProperty("name"),prop.getProperty("num"),prop.getProperty("email"));
	    
	    
	    String expectedMessage = prop.getProperty("error");
	    String actualMessage= gp.getErrorMsg();
	    System.out.println("expe"+expectedMessage);
	    System.out.println("act"+actualMessage);

	    try {
	        Assert.assertEquals(actualMessage, expectedMessage);
	        eu.writeExcel(expectedMessage, actualMessage, "Pass");
	    } catch (AssertionError e) {
	        eu.writeExcel(expectedMessage, actualMessage, "Fail");
	        throw e; 
	    }
	}
}


