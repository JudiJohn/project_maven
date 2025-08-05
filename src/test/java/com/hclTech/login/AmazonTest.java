package com.hclTech.login;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
public class AmazonTest {
      static WebDriver driver;
      @BeforeMethod
      public void launchBrowser() {
    	  driver=new ChromeDriver();
    	  driver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=674893540034&hvpos=&hvnetw=g&hvrand=6038460708247564872&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=1007788&hvtargid=kwd-64107830&hydadcr=14452_2316413&gad_source=1");
    	  System.out.println("Launch browser");
      }
      @Test(groups= {"Sanity"})
      public void testCase1() throws InterruptedException {
    	  driver.findElement(By.xpath("//*[@id=\"nav-link-accountList\"]/a")).click();
    	  Thread.sleep(2000);
    	  driver.findElement(By.xpath("//*[@id=\"ap_email_login\"]")).sendKeys("03743");
    	  driver.findElement(By.xpath("//*[@id=\"continue\"]/span/input")).click();
      }
      @Test(groups= {"Sanity","Smoke"})
      public void testCase2() {
    	  driver.findElement(By.xpath("//*[@id=\"nav-link-accountList\"]/a")).click();
    	  driver.findElement(By.xpath("//*[@id=\"ap_email_login\"]")).sendKeys("996543");
    	  driver.findElement(By.xpath("//*[@id=\"continue\"]/span/input")).click();
      }
      @Test(groups= {"Regression"})
      public void testCase3() {
    	  driver.findElement(By.xpath("//*[@id=\"nav-link-accountList\"]/a")).click();
    	  driver.findElement(By.xpath("//*[@id=\"claim-input-dropdown\"]/span/span")).click();
    	  driver.findElement(By.xpath("//*[@id=\"claim-input-dropdown-select-element_194\"]")).click();
    	  driver.findElement(By.xpath("//*[@id=\"ap_email_login\"]")).sendKeys("996543");
    	  driver.findElement(By.xpath("//*[@id=\"continue\"]/span/input")).click();
    
      }
      @Test(groups= {"Sanity"})
      public void testCase4() {
    	  driver.findElement(By.xpath("//*[@id=\"nav-link-accountList\"]/a")).click();
    	  driver.findElement(By.xpath("//*[@id=\"claim-input-dropdown\"]/span/span")).click();
    	  driver.findElement(By.xpath("//*[@id=\"claim-input-dropdown-select-element_108\"]")).click();
    	  driver.findElement(By.xpath("//*[@id=\"ap_email_login\"]")).sendKeys("996543");
    	  driver.findElement(By.xpath("//*[@id=\"continue\"]/span/input")).click();
      }
      @Test(groups= {"Sanity","Smoke","Regression"})
      public void testCase5() {
    	  driver.findElement(By.xpath("//*[@id=\"nav-link-accountList\"]/a")).click();
    	  driver.findElement(By.xpath("//*[@id=\"claim-input-dropdown\"]/span/span")).click();
    	  driver.findElement(By.xpath("//*[@id=\"claim-input-dropdown-select-element_105\"]")).click();
    	  driver.findElement(By.xpath("//*[@id=\"ap_email_login\"]")).sendKeys("996543");
    	  driver.findElement(By.xpath("//*[@id=\"continue\"]/span/input")).click();
      }
      @Test(groups= {"Sanity","Smoke"})
      public void testCase6() {
    	  driver.findElement(By.xpath("//*[@id=\"nav-link-accountList\"]/a")).click();
    	  driver.findElement(By.xpath("//*[@id=\"claim-input-dropdown\"]/span/span")).click();
    	  driver.findElement(By.xpath("//*[@id=\"claim-input-dropdown-select-element_116\"]")).click();
    	  driver.findElement(By.xpath("//*[@id=\"ap_email_login\"]")).sendKeys("996543");
    	  driver.findElement(By.xpath("//*[@id=\"continue\"]/span/input")).click();
      }
      @Test(groups= {"Smoke"})
      public void testCase7() {
    	  driver.findElement(By.xpath("//*[@id=\"nav-link-accountList\"]/a")).click();
    	  driver.findElement(By.xpath("//*[@id=\"claim-input-dropdown\"]/span/span")).click();
    	  driver.findElement(By.xpath("//*[@id=\"claim-input-dropdown-select-element_122\"]")).click();
    	  driver.findElement(By.xpath("//*[@id=\"ap_email_login\"]")).sendKeys("996543");
    	  driver.findElement(By.xpath("//*[@id=\"continue\"]/span/input")).click();
      }
      @Test(groups= {"Sanity"})
      public void testCase8() {
    	  driver.findElement(By.xpath("//*[@id=\"nav-link-accountList\"]/a")).click();
    	  driver.findElement(By.xpath("//*[@id=\"claim-input-dropdown\"]/span/span")).click();
    	  driver.findElement(By.xpath("//*[@id=\"claim-input-dropdown-select-element_128\"]")).click();
    	  driver.findElement(By.xpath("//*[@id=\"ap_email_login\"]")).sendKeys("996543");
    	  driver.findElement(By.xpath("//*[@id=\"continue\"]/span/input")).click();
      }
      @Test(groups= {"Smoke","Regression"})
      public void testCase9() {
    	  driver.findElement(By.xpath("//*[@id=\"nav-link-accountList\"]/a")).click();
    	  driver.findElement(By.xpath("//*[@id=\"claim-input-dropdown\"]/span/span")).click();
    	  driver.findElement(By.xpath("//*[@id=\"claim-input-dropdown-select-element_133\"]")).click();
    	  driver.findElement(By.xpath("//*[@id=\"ap_email_login\"]")).sendKeys("996543");
    	  driver.findElement(By.xpath("//*[@id=\"continue\"]/span/input")).click();
      }
      @Test(groups= {"Sanity"})
      public void testCase10() {
    	  driver.findElement(By.xpath("//*[@id=\"nav-link-accountList\"]/a")).click();
    	  driver.findElement(By.xpath("//*[@id=\"claim-input-dropdown\"]/span/span")).click();
    	  driver.findElement(By.xpath("//*[@id=\"claim-input-dropdown-select-element_138\"]")).click();
    	  driver.findElement(By.xpath("//*[@id=\"ap_email_login\"]")).sendKeys("996543");
    	  driver.findElement(By.xpath("//*[@id=\"continue\"]/span/input")).click();
      }
      @Test(groups= {"Sanity","Smoke"})
      public void testCase11() {
    	  driver.findElement(By.xpath("//*[@id=\"nav-link-accountList\"]/a")).click();
    	  driver.findElement(By.xpath("//*[@id=\"claim-input-dropdown\"]/span/span")).click();
    	  driver.findElement(By.xpath("//*[@id=\"claim-input-dropdown-select-element_142\"]")).click();
    	  driver.findElement(By.xpath("//*[@id=\"ap_email_login\"]")).sendKeys("996543");
    	  driver.findElement(By.xpath("//*[@id=\"continue\"]/span/input")).click();
      }
      @Test(groups= {"Sanity","Regression","Smoke"})
      public void testCase12() {
    	  driver.findElement(By.xpath("//*[@id=\"nav-link-accountList\"]/a")).click();
    	  driver.findElement(By.xpath("//*[@id=\"claim-input-dropdown\"]/span/span")).click();
    	  driver.findElement(By.xpath("//*[@id=\"claim-input-dropdown-select-element_164\"]")).click();
    	  driver.findElement(By.xpath("//*[@id=\"ap_email_login\"]")).sendKeys("996543");
    	  driver.findElement(By.xpath("//*[@id=\"continue\"]/span/input")).click();
      }
      @Test(groups= {"Sanity"})
      public void testCase13() {
    	  driver.findElement(By.xpath("//*[@id=\"nav-link-accountList\"]/a")).click();
    	  driver.findElement(By.xpath("//*[@id=\"claim-input-dropdown\"]/span/span")).click();
    	  driver.findElement(By.xpath("//*[@id=\"claim-input-dropdown-select-element_172\"]")).click();
    	  driver.findElement(By.xpath("//*[@id=\"ap_email_login\"]")).sendKeys("996543");
    	  driver.findElement(By.xpath("//*[@id=\"continue\"]/span/input")).click();
      }
      @Test(groups= {"Smoke"})
      public void testCase14() {
    	  driver.findElement(By.xpath("//*[@id=\"nav-link-accountList\"]/a")).click();
    	  driver.findElement(By.xpath("//*[@id=\"claim-input-dropdown\"]/span/span")).click();
    	  driver.findElement(By.xpath("//*[@id=\"claim-input-dropdown-select-element_176\"]")).click();
    	  driver.findElement(By.xpath("//*[@id=\"ap_email_login\"]")).sendKeys("996543");
    	  driver.findElement(By.xpath("//*[@id=\"continue\"]/span/input")).click();
      }
      @Test(groups= {"Sanity","Regression","Smoke"})
      public void testCase15() {
    	  driver.findElement(By.xpath("//*[@id=\"nav-link-accountList\"]/a")).click();
    	  driver.findElement(By.xpath("//*[@id=\"claim-input-dropdown\"]/span/span")).click();
    	  driver.findElement(By.xpath("//*[@id=\"claim-input-dropdown-select-element_184\"]")).click();
    	  driver.findElement(By.xpath("//*[@id=\"ap_email_login\"]")).sendKeys("996543");
    	  driver.findElement(By.xpath("//*[@id=\"continue\"]/span/input")).click();
      }
      @Test(groups= {"Sanity","Regression","Smoke"})
      public void testCase16() {
    	  driver.findElement(By.xpath("//*[@id=\"nav-link-accountList\"]/a")).click();
    	  driver.findElement(By.xpath("//*[@id=\"claim-input-dropdown\"]/span/span")).click();
    	  driver.findElement(By.xpath("//*[@id=\"claim-input-dropdown-select-element_107\"]")).click();
    	  driver.findElement(By.xpath("//*[@id=\"ap_email_login\"]")).sendKeys("9942283298");
    	  driver.findElement(By.xpath("//*[@id=\"continue\"]/span/input")).click();
      }
      @Test(groups= {"Sanity","Regression","Smoke"})
      public void testCase17() {
    	  driver.navigate().back();
    	  driver.findElement(By.xpath("//*[@id=\"twotabsearchtextbox\"]")).click();
    	  driver.findElement(By.xpath("//*[@id=\"twotabsearchtextbox\"]")).sendKeys("TV");
    	  driver.findElement(By.xpath("//*[@id=\"nav-search-submit-button\"]")).click();
      }
      @AfterMethod
      public void closeBrowser() {
    	  driver.close();
    	  System.out.println("browser closed...");
      }
}
