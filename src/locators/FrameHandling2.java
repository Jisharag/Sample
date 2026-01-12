package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameHandling2 {

	public static void main(String[] args) throws InterruptedException{
		System.setProperty("webdriver.chrome.driver", "C:\\Selenium\\Web Driver\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.hyrtutorials.com/p/frames-practice.html");
		driver.manage().window().maximize();
		
		WebElement frame1 = driver.findElement(By.id("frm1"));
		driver.switchTo().frame(frame1);
		driver.findElement(By.id("selectnav2")).click();
		Thread.sleep(2500);
		driver.switchTo().defaultContent();
		WebElement frame2 = driver.findElement(By.name("frm2"));
		driver.switchTo().frame(frame2);
		driver.findElement(By.id("firstName")).sendKeys("Selenium");
		Thread.sleep(2000);
		driver.switchTo().defaultContent();
		driver.quit();

	

	}

}
