package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;

public class LacatorProgram {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","C:\\Selenium\\Web Driver\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://wedsindia.in/");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//*[@id=\"shopify-section-header-inline\"]/div/div/div/div[4]/div/div[1]/div/form/div/input")).sendKeys("sarees" + Keys.ENTER);
		
        driver.findElement(By.className("bee-search-header__input bee-input__currentcolor")).click();
		
        driver.quit();
        

	}

}
