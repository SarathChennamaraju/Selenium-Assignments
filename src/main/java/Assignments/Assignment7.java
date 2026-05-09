package Assignments;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Assignment7 {

	WebDriver driver;

	@BeforeMethod
	public void Setup() throws InterruptedException {

		driver = new ChromeDriver();

		driver.get("https://the-internet.herokuapp.com/javascript_alerts");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	}

	@Test
	public void LoginTest() {
		
		driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click(); //first click the element and get the alert
		
		Alert alert=driver.switchTo().alert(); // then switch to the alert

		Assert.assertEquals(alert.getText(), "I am a JS Alert");

		alert.accept();
		
		driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
		
		Assert.assertEquals(alert.getText(), "I am a JS Confirm");

		alert.accept();
		
		driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
			
		alert.sendKeys("selenium");
		
		alert.accept();

		Assert.assertEquals(driver.findElement(By.id("result")).getText(), "You entered: selenium");

	}

	@AfterMethod
	public void tearDown() {

		driver.quit();

	}
}
