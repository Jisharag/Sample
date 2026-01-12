package locators;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;

import com.google.common.io.Files;

public class BookswagonLocator {

	public static void main(String[] args) throws IOException,InterruptedException{
	System.setProperty("webdriver.chrome.driver", "C:\\Selenium\\Web Driver\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	ChromeDriver driver = new ChromeDriver();
	driver.get("https://www.bookswagon.com");
	driver.manage().window().maximize();
	
	driver.findElement(By.xpath("//*[@id=\"aspnetForm\"]/nav/div/div/div/ul/li[2]/a")).click();
	driver.findElement(By.xpath("//*[@id=\"site-wrapper\"]/div[3]/div/div[2]/div/div[2]/div[2]/div[1]/div/div[6]/a/img")).click();
	driver.findElement(By.xpath("//*[@id=\"listSearchResult\"]/div[4]/div[2]/a/img")).click();
	driver.findElement(By.id("btnAddtocart")).click();
	driver.findElement(By.id("btnGotocart")).click();
	
	File f = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	Files.copy(f, new File("C:\\Users\\JISHA\\OneDrive\\Pictures\\Screenshots\\bookswagon.jpg"));
	Thread.sleep(4000);
	driver.quit();
	}

}
