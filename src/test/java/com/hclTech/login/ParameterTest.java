package com.hclTech.login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParameterTest {
	static WebDriver driver;
@BeforeMethod
public void launch() {
	driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.saucedemo.com/v1/");
}
@Test
@Parameters({"username","password"})
public void loginTest(String username,String password) {
	driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys(username);
	driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys(password);
	driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
	System.out.println("Username: "+username);
	System.out.println("Password: "+password);
	}
@AfterMethod
public void close() {
	driver.close();
}
}
