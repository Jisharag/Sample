package locators;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandling {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\Selenium\\Web Driver\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
        driver.get("https://demoqa.com/browser-windows");
        driver.manage().window().maximize();
        
        
        String parentWindow = driver.getWindowHandle();
        System.out.println("Parent Window ID: " + parentWindow);
        driver.findElement(By.id("windowButton")).click();
        Set<String> allWindows = driver.getWindowHandles();
        for (String window : allWindows) { 
        	if (! window.equals(parentWindow)) {
        driver.switchTo().window(window);
        System.out.println("Child Window Text : " + driver.findElement(By.id("sampleHeading")).getText());
          driver.close();
        }
        }
        driver.switchTo().window(parentWindow);
        System.out.println("Back to Parent Window");
        driver.quit();
	}

}
