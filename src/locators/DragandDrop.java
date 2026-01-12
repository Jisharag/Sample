package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragandDrop {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\Selenium\\Web Driver\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://jqueryui.com/droppable/");
		driver.manage().window().maximize();
		
		WebElement w = driver.findElement(By.xpath("//*[@id=\"g-container-main\"]"));
		driver.switchTo().frame(w);
		Actions d = new Actions(driver);
	    d.dragAndDrop(driver.findElement(By.xpath("//*[@id=\"draggable\"]")),
        driver.findElement(By.xpath("//*[@id=\"droppable\"]"))).build().perform();
	}
	
}
