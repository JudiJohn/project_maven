package com.hclTech.login;
 
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;
 
public class CasesTest {
 
	static WebDriver driver;
	@BeforeMethod
	public void launchbrowser()
	{
	    driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		System.out.println("Page is launching.");
		
	}
	// enter valid credentials
	@Test
	public void testcase1() throws InterruptedException
	{
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standard_user");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce");
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		Thread.sleep(2000);
		System.out.println("Running smoke test: Valid Login");
	}
	// blank user name
	@Test
	public void testcase2() throws InterruptedException
	{
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce");
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		Thread.sleep(2000);
	}
// blank password
	@Test
	public void testcase3() throws InterruptedException
	{
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standard_user");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		Thread.sleep(2000);
 
	}	
// blank username and password
	@Test
	public void testcase4() throws InterruptedException	{
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("");
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		Thread.sleep(2000);
	}
	//Blocked username
	@Test
	public void testcase5() throws InterruptedException
	{
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("locked_out_user");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce");
		System.out.print("Epic sadface: Sorry, this user has been locked out.\r\n");
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		Thread.sleep(2000);
	}
 
	
	@AfterMethod
	public void closebrowser()
	{
		driver.quit();
		System.out.println("Page is closed");
	}
}
