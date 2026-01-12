package locators;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;

public class MobileLocator {

	public static void main(String[] args) throws IOException,InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Selenium\\Web Driver\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in");
		driver.manage().window().maximize();
		
           driver.findElement(By.id("twotabsearchtextbox")).sendKeys("mobiles");
	       driver.findElement(By.id("nav-search-submit-button")).click();
		driver.findElement(By.className("nav-input nav-progressive-attribute")).click();
		driver.findElement(By.name("field-keywords")).click();
		Thread.sleep(5000);
        driver.quit();
	}

}
