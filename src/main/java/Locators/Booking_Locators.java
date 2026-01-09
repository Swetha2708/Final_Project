package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class Booking_Locators {
	
	WebDriver driver;
	
	//Constructor
	
	public Booking_Locators(WebDriver driver){
		this.driver=driver;
		
	}
	
	//Locators
	By From_loc=By.xpath("//select[@name='fromPort']");
	By to_loc=By.xpath("//select[@name='toPort']");
	By click_loc= By.xpath("//input[@type='submit']");
	
	
	//Action methods
	
	
    public void selecting_places(String from, String To)
    {
    	
    	WebElement from_place= driver.findElement(From_loc);
    	Select d1= new Select(from_place);
    	d1.selectByVisibleText(from);
    	
    	
    	WebElement to_place= driver.findElement(to_loc);
    	Select d2= new Select(to_place);
    	d2.selectByVisibleText(To);
    	
    	
    }
    
    public void confirm() {
    	
    	driver.findElement(click_loc).click();
    }
    
 
}
