package Com.Project1;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Com.Base.Base_Class;
import Com.Pom.LoginPage;

public class Adactin_Hotel extends Base_Class {
	public static void main(String[] args) throws InterruptedException, IOException {
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		browserLaunch("chrome");
		get("https://adactinhotelapp.com/");
		
		LoginPage lp=new LoginPage();
		
		/*WebElement newregister = lp.getNewregister();
		clicking(newregister);
		
		WebElement regname = lp.getRegname();
		passvalues(regname, "rajavenkat");
		
		WebElement regpassword = lp.getRegpassword();
		passvalues(regpassword,"Rajapasswrd@143");
		
		WebElement confpassword = lp.getConfpassword();
		passvalues(confpassword,"Rajapasswrd@143");
		
		WebElement fullname = lp.getFullname();
		passvalues(fullname, "rajavenkatan");
		
		WebElement regmail = lp.getRegmail();
		passvalues(regmail, "rajendra9346@gmail.com");
		
		sleeping(10000);
		
		WebElement checkbox = lp.getCheckbox();
		clicking(checkbox);
		
		WebElement submit = lp.getSubmit();
		clicking(submit);
		
		WebDriverWait mywait = new WebDriverWait(driver,Duration.ofSeconds(10));
		mywait.until(ExpectedConditions.elementToBeClickable(submit));
		
		alertaccept();
		
		driver.findElement(By.xpath("//a[text()='Click here to login']")).click(); 
		*/
		WebElement getusername = lp.getusername();
		clicking(getusername);
		passvalues(getusername,"engineeringcollege" );
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='username']")));

		
		WebElement password = lp.getPassword();
		passvalues(password, "MH27YT");
		
		driver.findElement(By.xpath("//input[@id='login']")).click();
		
		//home page
		
		WebElement location = driver.findElement(By.xpath("//select[@id='location']"));
		selectByValue(location,"New York");
		
		
		WebElement hotels = driver.findElement(By.xpath("//select[@id='hotels']"));
		selectByValue(hotels,"Hotel Sunshine");
		
		WebElement room = driver.findElement(By.xpath("//select[@id='room_type']"));
		selectByValue(room,"Super Deluxe");
		
		WebElement roomnum = driver.findElement(By.xpath("//select[@id='room_nos']"));
		selectByValue(roomnum,"4");
		
		WebElement checkin = driver.findElement(By.xpath("//input[@id='datepick_in']"));
		checkin.clear();
		passvalues(checkin, "14/09/2025");
		
		WebElement checkout = driver.findElement(By.xpath("//input[@id='datepick_out']"));
		checkout.clear();
		passvalues(checkout, "16/09/2025");
		
		WebElement adultroom = driver.findElement(By.xpath("//select[@id='adult_room']"));
		
		selectByValue(adultroom,"2");
		
		WebElement childroom = driver.findElement(By.xpath("//select[@id='child_room']"));
	
		selectByValue(childroom,"0");
		
		WebElement button = driver.findElement(By.xpath("//input[@id='Submit']"));
		clicking(button);
		
		driver.findElement(By.xpath("//input[@id='radiobutton_0']")).click();
		
		driver.findElement(By.xpath("//input[@id='continue']")).click();
		
		WebElement firstname = driver.findElement(By.xpath("//input[@id='first_name']"));
		passvalues(firstname,"raju");
		
		WebElement lastname = driver.findElement(By.xpath("//input[@id='last_name']"));
		passvalues(lastname,"rajendra");
		
		WebElement billAD = driver.findElement(By.xpath("//textarea[@id='address']"));
		passvalues(billAD,"rajendra \n 123 MG Road \n Chennai \n Tamilnadu");
		
		WebElement cc_no = driver.findElement(By.xpath("//input[@id='cc_num']"));
		passvalues(cc_no,"9567843267548790");
		
		WebElement cc_Type= driver.findElement(By.xpath("//select[@id='cc_type']"));
		selectByValue(cc_Type, "AMEX");
		
		WebElement cc_ExpMonth= driver.findElement(By.xpath("//select[@id='cc_exp_month']"));
		selectByValue(cc_ExpMonth, "8");
		
		WebElement cc_ExpYear= driver.findElement(By.xpath("//select[@id='cc_exp_year']"));
		selectByValue(cc_ExpYear, "2030");
		
		WebElement cvv = driver.findElement(By.xpath("//input[@id='cc_cvv']"));
		passvalues(cvv, "1234");
		
		sleeping(3000);
		screenshot("image2");
		WebElement book= driver.findElement(By.xpath("//input[@id='book_now']"));
		clicking(book);
		Thread.sleep(3000);
		
		// driver.findElement(By.xpath("//input[@id='my_itinerary']")).click();
		
		
		WebDriverWait waits = new WebDriverWait(driver,Duration.ofSeconds(10));
		waits.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='my_itinerary']")));
		
		driver.findElement(By.xpath("//input[@id='my_itinerary']")).click();
		
		//driver.findElement(By.xpath("//input[@id='my_itinerary']")).click();
		screenshot("image3");
	
		
		
	}

}
