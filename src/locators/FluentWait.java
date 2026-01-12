package locators;

        import java.time.Duration;
		import org.openqa.selenium.By;
		import org.openqa.selenium.WebDriver;
		import org.openqa.selenium.WebElement;
		import org.openqa.selenium.chrome.ChromeDriver;
		import org.openqa.selenium.support.ui.ExpectedConditions;
		import org.openqa.selenium.support.ui.WebDriverWait;

		public class FluentWait {

		    public static void main(String[] args) {
		    	System.setProperty("webdriver.chrome.driver", "C:\\Selenium\\Web Driver\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		        WebDriver driver = new ChromeDriver();
		        driver.get("https://www.amazon.in");
		        driver.manage().window().maximize();
		        
		        // Explicit Wait
		        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		        WebElement searchBox = wait.until(
		            ExpectedConditions.visibilityOfElementLocated(
		                By.id("twotabsearchtextbox"))
		        );

		        searchBox.sendKeys("Mobiles");

		        driver.quit();
		    }
		}


	