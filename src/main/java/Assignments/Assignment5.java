package Assignments;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;

import org.testng.annotations.AfterTest;

import org.testng.annotations.BeforeMethod;

import org.testng.annotations.BeforeTest;

import org.testng.annotations.Test;

public class Assignment5 {

	WebDriver driver;
	@BeforeMethod
	public void browserLaunch() {
		driver=new ChromeDriver(setChromeOptions());
		driver.get("https://selenium-prd.firebaseapp.com/");
		driver.manage().window().maximize();
	}
	
		public ChromeOptions setChromeOptions() {
	        Map<String, Object> prefs = new HashMap<>();
	        prefs.put("credentials_enable_service", false);
	        prefs.put("profile.password_manager_enabled", false);
	        prefs.put("profile.password_manager_leak_detection", false);

	        ChromeOptions co = new ChromeOptions();
	        co.setExperimentalOption("prefs", prefs);
	        co.addArguments("--disable-notifications");
	        return co;
	}
		
		@Test
		 public void Mousehover() throws InterruptedException {

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        
	        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("email_field")));

	        driver.findElement(By.id("email_field")).sendKeys("admin123@gmail.com");
	        driver.findElement(By.id("password_field")).sendKeys("admin123");
	        driver.findElement(By.xpath("//button[text()='Login to Account']")).click();
	        Thread.sleep(2000);

	        Actions a = new Actions(driver);
	        
	        for (int i = 0; i < 2; i++) {
				a.moveToElement(driver.findElement(By.xpath("//button[normalize-space()='Intractions']"))).pause(1000)
						.click(driver.findElement(By.xpath("//a[text()='Double Click']"))).build().perform();
			}
	        int count = 0;
	        for (int i = 0; i < 5; i++) {
		
		  a.doubleClick(driver.findElement(By.xpath("//button[text()='Double Click']"))).pause(1000).build().perform();
	        }
         //  Assert.assertEquals(driver.findElement(By.id("Selenium")).getText(),"Count = 5");
	       
		}
		@AfterMethod
		public void tearDown() {

			driver.quit();

		}    
	
	}

