package locators;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ConfirmAlert {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\Selenium\\Web Driver\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/alerts");
		driver.manage().window().maximize();
		
		 driver.findElement(By.id("confirmButton")).click();
	        Thread.sleep(2000);

	        Alert confirmAlert = driver.switchTo().alert();
	        System.out.println("Confirm Alert Text: " + confirmAlert.getText());
	        confirmAlert.accept(); 
	       
	        Thread.sleep(3000);
	        driver.quit();

	}

}
