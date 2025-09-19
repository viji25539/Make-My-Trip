package Utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class DriverUtil {
	private static WebDriver driver;
	public static WebDriver getDriver(String browser) {
		if(browser.equals("chrome")) {
			driver=new ChromeDriver();
			return driver;
		}
		else if(browser.equals("edge")) {
			System.setProperty("webdriver.edge.driver","C:\\Users\\2425544\\Downloads\\edgedriver_win32\\msedgedriver.exe");
			driver=new EdgeDriver();
			return driver;
		}
		else {
			return null;
		}
		
	}

}
