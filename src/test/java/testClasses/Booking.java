package testClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import Locators.Booking_Locators;


public class Booking {
	WebDriver driver;
	
	
	 @Test (priority=1)
	  public void g() {
		 
		  driver= new ChromeDriver();
		  driver.get("https://blazedemo.com/");
		  driver.manage().window().maximize();	  	  
	  }
	

  @Test (priority=2)
  public void f() {
	  
	//  Booking_Locators bl= new Booking_Locators(driver);
	  Booking_Locators bl= new Booking_Locators(driver);
	  
	  bl.selecting_places("Paris", "London");
	  
  }
  
  
  @Test (priority=3)
  public void c() {
	  
	  Booking_Locators bl= new Booking_Locators(driver);
	  bl.confirm();
	  
	  System.out.println("test case is passed");

  
  }
  
  
}
