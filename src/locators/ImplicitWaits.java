package locators;
        
        import java.time.Duration;
		import org.openqa.selenium.By;
		import org.openqa.selenium.chrome.ChromeDriver;
		
		public class ImplicitWaits {

		

		    public static void main(String[] args) {
		    	System.setProperty("webdriver.chrome.driver", "C:\\Selenium\\Web Driver\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe"); 
		        ChromeDriver driver = new ChromeDriver();
		        driver.get("https://www.amazon.in");
		        // Implicit Wait
		        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

                driver.findElement(By.id("twotabsearchtextbox"))
		              .sendKeys("Books");
    
		        driver.quit();
		    }
		}


	


