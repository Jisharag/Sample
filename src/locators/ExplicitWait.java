package locators;
     
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;


public class ExplicitWait {


		    public static void main(String[] args) {
		    	System.setProperty("webdriver.chrome.driver", "C:\\Selenium\\Web Driver\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe"); 
		        ChromeDriver driver = new ChromeDriver();
		        driver.get("https://www.amazon.in");
		        driver.manage().window().maximize();
		        
		        driver.findElement(By.id("twotabsearchtextbox"))
	              .sendKeys("Laptop");

	        // Click search button
	        driver.findElement(By.id("nav-search-submit-button")).click();

	        // Create Fluent Wait
	        Wait<WebDriver> wait = new FluentWait<WebDriver>(driver)
	                .withTimeout(Duration.ofSeconds(20))     // Maximum wait time
	                .pollingEvery(Duration.ofSeconds(2))     // Polling interval
	                .ignoring(Exception.class);               // Ignore exceptions

	        // Wait until first product is visible
	        WebElement firstProduct = wait.until(driver1 ->
	                driver1.findElement(By.xpath("//span[@class='a-size-medium a-color-base a-text-normal']")));

	        // Print product name
	        System.out.println("First Product Name: " + firstProduct.getText());


		        driver.quit();
		    }
		}


	