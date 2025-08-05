package com.hclTech.login;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DependsOnTest {
	static WebDriver driver;
@BeforeMethod
public void launch() {
	driver=new ChromeDriver();
	driver.get("https://www.saucedemo.com/v1/");
	System.out.println("browser is launched..");
}
@Test
public void login() {
	driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standard_user");
	driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce");
	driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
	}
@Test(dependsOnMethods= {"login"})
public void logout() throws InterruptedException {
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"menu_button_container\"]/div/div[3]/div")));
	driver.findElement(By.xpath("//*[@id=\"menu_button_container\"]/div/div[3]/div")).click();
	Thread.sleep(1000);
	driver.findElement(By.xpath("//*[@id=\"logout_sidebar_link\"]")).click();
}
@AfterMethod
public void close() {
	driver.close();
	System.out.println("browser is closing");
}
}
