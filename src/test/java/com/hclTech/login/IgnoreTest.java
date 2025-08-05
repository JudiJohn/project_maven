package com.hclTech.login;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Ignore;
import org.testng.annotations.Test;

public class IgnoreTest {
	static WebDriver driver;
	@BeforeTest
	public void beforeTest() {
		driver=new ChromeDriver();
		System.out.println("Opening browser....");
		  driver.get("https://www.flipkart.com/");
	}
	@Test
	public void testCase1() {
		driver.findElement(By.xpath("//*[@id=\\\"container\\\"]/div/div[1]/div[1]/div[2]/div[2]/form/div/div/input")).click();
		driver.findElement(By.xpath("/html/body/div[4]/div/span")).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); 
     	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"container\"]/div/div[2]/div/div/span[4]")));
		driver.findElement(By.xpath("//*[@id=\"container\"]/div/div[2]/div/div/span[4]")).click();
		System.out.println("Testcase1");
	}
  @Test(enabled=false)
  public void testToSkip() {
	  driver.findElement(By.xpath("//*[@id=\"container\"]/div/div[2]/div/div/span[3]")).click();
	  System.out.println("skipped");
	  }
  @Ignore
  @Test
  public void testToIgnore() {
	  driver.findElement(By.xpath("//*[@id=\"container\"]/div/div[1]/div[1]/div[2]/div[2]/form/div/div/input")).click();
	  System.out.println("ignored");
	  }
  @Test
  public void testCase2() {
	  driver.findElement(By.xpath("//*[@id=\"container\"]/div/div[1]/div[1]/div[2]/div[2]/form/div/div/input")).sendKeys("TV");
	  System.out.println("testcase 2");
  }
  @AfterTest
  public void closeBrowser() {
	  driver.close();
	  System.out.println("browser closed...");
  }
 
}
