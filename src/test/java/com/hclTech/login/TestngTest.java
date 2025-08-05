package com.hclTech.login;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class TestngTest {
	static WebDriver driver;
@BeforeMethod(groups= {"Smoke"})
public void launchBrowser() throws InterruptedException {
	//WebDriverManager.edgedriver().setup(); 
	System.setProperty("webdriver.edge.driver", "C:\\Users\\judith.shalomjoyj\\Downloads\\edgedriver_win64\\msedgedriver.exe");
	driver=new EdgeDriver();
	driver.manage().window().maximize();
	System.out.println("browser launching....");
	driver.get("https://www.saucedemo.com/v1/");
	Thread.sleep(2000);
}
@Test(groups= {"Smoke","Sanity"})
public void testCase1() throws InterruptedException {
driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standarduser");
Thread.sleep(2000);
	driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce");
	Thread.sleep(2000);
	driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
	Thread.sleep(2000);
}
@Test(groups= {"Smoke"})
public void testCase2()  {
	driver.findElement(By.xpath("//*[@id=\"user-name\"]")).clear();
	driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standard_user");
	driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce");
	driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
}

@AfterMethod(groups= {"Smoke"})
public void closingBrowser() {
	driver.quit();
	System.out.println("browser closed....");
}
}
