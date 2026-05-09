package Assignments;

import java.time.Duration;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.annotations.AfterMethod;

import org.testng.annotations.AfterTest;

import org.testng.annotations.BeforeMethod;

import org.testng.annotations.BeforeTest;

import org.testng.annotations.Test;

public class Assignment1 {

	WebDriver driver;


	@BeforeMethod
	public void Setup() throws InterruptedException {

		driver = new ChromeDriver();

		driver.get("https://the-internet.herokuapp.com/login");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	}


	@Test
	public void LoginTest() {

		driver.findElement(By.id("username")).sendKeys("tomsmith");

		driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");

		driver.findElement(By.xpath("//Button[@type='submit']")).click();

		System.out.println(driver.findElement(By.id("flash")).getText());

		System.out.println(driver.findElement(By.id("flash")).getCssValue("border-color"));

		// driver.findElement(By.xpath("//a[@href='/logout']")).click();

		driver.findElement(By.linkText("Logout")).click();

		System.out.println(driver.findElement(By.id("flash")).getText());

	}

	
	@AfterMethod
	public void tearDown() {

		driver.quit();

	}
}
