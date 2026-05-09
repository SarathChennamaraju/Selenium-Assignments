package Assignments;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Assignment6 {
	
	WebDriver driver;


	@BeforeMethod
	public void Setup() throws InterruptedException {

		driver = new ChromeDriver();

		driver.get("https://demo.guru99.com/test/guru99home/");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		

	}


	@Test
	public void LoginTest() {
		
		String HomeId = driver.getWindowHandle(); // not needed.
		
		driver.switchTo().frame("a077aa5e"); 
		
		//<a href="http://www.guru99.com/live-selenium-project.html"><img src="Jmeter720.png"></a>

		driver.findElement(By.xpath("//img[@src='Jmeter720.png']")).click();
		
		driver.switchTo().defaultContent(); //** switch from frame to page before switching to new window
		
		
		
		Set<String> allWindowIds =driver.getWindowHandles();
		
		for(String WindowId:allWindowIds ) {
				
				driver.switchTo().window(WindowId);
				
				if(driver.getTitle().equals("Selenium Live Project for Practice")) {  //switch to window which has "Selenium Live Project for Practice" as title.
					
					break;
			}
			
		}
		
		WebDriverWait myWait=new WebDriverWait(driver, Duration.ofSeconds(10));
		myWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[text()='Top Tutorials']")));
		
		Actions a = new Actions(driver);
		
		//p[text()='Top Tutorials']/ancestor::div[@class='kt-inside-inner-col']/descendant::span[@class='kt-blocks-info-box-title']
		
		//span[@class='kt-blocks-info-box-title']
		
		a.scrollToElement(driver.findElement(By.xpath("//p[text()='Top Tutorials']"))).pause(1000).perform();
		
		List<WebElement> texts = driver.findElements(By.xpath("//span[@class='kt-blocks-info-box-title']"));
		
		for(WebElement text: texts) {
			
			System.out.println(text.getText());
		}
		
		
		
	}

	
	@AfterMethod
	public void tearDown() {

		driver.quit();

	}
}
