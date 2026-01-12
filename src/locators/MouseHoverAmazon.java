package locators;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHoverAmazon {

	public static void main(String[] args) throws InterruptedException,IOException {
	System.setProperty("webdriver.chrome.driver","C:\\Selenium\\Web Driver\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	ChromeDriver driver = new ChromeDriver();
	driver.get("https://www.amazon.in");
	driver.manage().window().maximize();
	
	WebElement accountList = driver.findElement(By.xpath("//*[@id=\"nav-link-accountList\"]/a/span"));
	Actions actions = new Actions(driver);
	actions.moveToElement(accountList).click().perform();
	Thread.sleep(3000);
    driver.quit();
	}

}
