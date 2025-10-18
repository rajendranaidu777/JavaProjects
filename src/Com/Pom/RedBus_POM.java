package Com.Pom;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Com.Base.Base_Class;

public class RedBus_POM extends Base_Class {
	
	public RedBus_POM() {
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="(//div[contains(@class,'labelCityWrapper___fd5744')])[1]")
	private WebElement from;
	@FindBy(xpath="(//div[@class='srcDestWrapper___e67e69' and @role='button'])[2]")
	private WebElement to;
	@FindBy(xpath="//button[contains(@class,'primaryButton___3262c2')]")
	private WebElement search;

	
	public WebElement getFrom() {
		return from;
	}


	public WebElement getTo() {
		return to;
	}


	public WebElement getSearch() {
		return search;
	}


	public static void datepicker() {
		String exp_year="December 2025";
		String exp_Date="2";
		driver.findElement(By.xpath("//div[@class='dateInputWrapper___c8345a']")).click();
		List<WebElement> dates= driver.findElements(By.xpath("//ul[contains(@class,'datesWrap___add8bb')]//li"));    
		while(true) {
        	WebElement monthyear = driver.findElement(By.xpath("//p[contains(@class,'monthYear___2b924f')]"));
        	String current_monthyear=monthyear.getText();
        	
        	if(current_monthyear.equalsIgnoreCase(exp_year)) {
        		break;
        	}
        	
        	driver.findElement(By.xpath("(//i[@role='button'])[2]")).click();
        	
        }
        
       
		    
      
	}
}
