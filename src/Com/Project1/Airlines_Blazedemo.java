package Com.Project1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import Com.Base.Base_Class;

public class Airlines_Blazedemo extends Base_Class{
	public static void main(String[] args) throws InterruptedException {
	
		
		browserLaunch("Chrome");
		get("https://blazedemo.com/");
		WebElement element = driver.findElement(By.xpath("//select[@name='fromPort']"));
		//clicking(element);
		Select drop = new Select(element);
		sleeping(2000);
		drop.selectByValue("Mexico City");
		WebElement element2 = driver.findElement(By.xpath("//select[@name='toPort']"));
		Select drop1 = new Select(element2);
		sleeping(2000);
		drop1.selectByValue("London");
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		sleeping(2000);
		List<WebElement> rows = driver.findElements(By.xpath("//table[@class='table']//tbody/tr"));
        double min=Double.MAX_VALUE;
        WebElement targetrow=null;
		for(WebElement price:rows) {
            WebElement cell=price.findElement(By.xpath(".//td[6]"));
			String text=cell.getText().replaceAll("[^0-9]", "");
			System.out.println("All prices: "+text);
	        Double value=Double.parseDouble(text);
			
	        if(value<min) {
				min=value;
				targetrow=price.findElement(By.xpath(".//td[1]//input"));
		    }
		}
		System.out.println("min value is: "+min);
		
		if(targetrow != null) {
		targetrow.click();
		}
	System.out.println(min);
	
	//Edit final page
	WebElement name = driver.findElement(By.xpath("//input[@id='inputName']"));
	passvalues(name,"Admin");

	WebElement passw = driver.findElement(By.xpath("//input[@id='address']"));
	passvalues(passw,"password123");
	
	WebElement city = driver.findElement(By.xpath("//input[@id='city']"));
	passvalues(city,"chittoor");
	
	WebElement state = driver.findElement(By.xpath("//input[@id='state']"));
	passvalues(state,"AP");
	
	
	WebElement zipcode = driver.findElement(By.xpath("//input[@id='zipCode']"));
	passvalues(zipcode,"12345");
	
	WebElement creditcard = driver.findElement(By.xpath("//select[@id='cardType']"));
	Select select = new Select(creditcard);
	select.selectByValue("amex");
	WebElement creditcard_num = driver.findElement(By.xpath("//input[@id='creditCardNumber']"));
	passvalues(creditcard_num,"123456789");
	
	WebElement month = driver.findElement(By.xpath("//input[@id='creditCardMonth']"));
	passvalues(month,"9");
	
	
	WebElement year = driver.findElement(By.xpath("//input[@id='creditCardYear']"));
	passvalues(year,"2005");
	
	WebElement nameoncard = driver.findElement(By.xpath("//input[@id='nameOnCard']"));
	passvalues(nameoncard,"raj");
	
	driver.findElement(By.xpath("//input[@id='rememberMe']")).click();
	
	driver.findElement(By.xpath("//input[@type='submit']")).click();
	
}
}