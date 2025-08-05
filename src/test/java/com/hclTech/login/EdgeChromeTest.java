package com.hclTech.login;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class EdgeChromeTest {
	static WebDriver driver;
  @Parameters("browser")
  @BeforeClass
  public void setup(String browser) {
	  if(browser.equalsIgnoreCase("chrome")) {
		  driver=new ChromeDriver();
	  }
	  else if(browser.equalsIgnoreCase("edge")) {
		  System.setProperty("webdriver.edge.driver", "C:\\Users\\judith.shalomjoyj\\Downloads\\edgedriver_win64\\msedgedriver.exe");
		  driver=new EdgeDriver();
		  }
	  else {
	  throw new IllegalArgumentException("Browser not supported"); 
		  }
	  driver.manage().window().maximize();
		  }
      @Test
	  public void openApp() {
	  driver.get("https://www.saucedemo.com/v1/");
	  System.out.println("Title: " + driver.getTitle());
		  }
	   @AfterClass
	   public void tearDown() {
	   driver.quit();
		  }	 
  }

