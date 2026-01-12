package locators;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandling2 {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\Selenium\\Web Driver\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/windows");
        driver.manage().window().maximize();
        
        String parentWindowHandle = driver.getWindowHandle();
        System.out.println("Parent Window Title: " + driver.getTitle());
        System.out.println("Parent Window Handle: " + parentWindowHandle);
        driver.findElement(By.linkText("Click Here")).click();
        Set<String> allWindowHandles = driver.getWindowHandles();
        Iterator<String> iterator = allWindowHandles.iterator();
        String childwindow = iterator.next();
        driver.switchTo().window(childwindow);
        
        System.out.println("Child Window Title: " + driver.getTitle());
        String childText = driver.findElement(By.tagName("h3")).getText();
        System.out.println("Text on Child Window: " + childText);
        driver.close();
        driver.switchTo().window(parentWindowHandle);
        System.out.println("Switched back to Parent Window Title: " + driver.getTitle());
        //driver.quit();

	}

}
