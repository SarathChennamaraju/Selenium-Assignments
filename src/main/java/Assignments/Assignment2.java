package Assignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Assignment2 {
	
	WebDriver driver;


	@BeforeMethod
	public void Setup() throws InterruptedException {

		driver = new ChromeDriver();

		driver.get("https://www.facebook.com/");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	}


	@Test
	public void LoginTest() {

		driver.findElement(By.xpath("//a[@aria-label='Create new account']")).click();
		
		driver.findElement(By.xpath("//div[@aria-label='Select day']")).sendKeys("21");
		
		driver.findElement(By.xpath("//span[text()='Month']")).sendKeys("February");
		
		driver.findElement(By.xpath("//span[text()='Year']")).sendKeys("2001");
		
	}

	
	@AfterMethod
	public void tearDown() {

		driver.quit();

	}
}
