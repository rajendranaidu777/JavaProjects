package Com.Pom;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Com.Base.Base_Class;

public class redbus_project extends Base_Class{
	public static void main(String[] args) throws InterruptedException {
		 browserLaunch("Chrome");
		 get("https://www.redbus.in/railways");
		 
		 WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		 WebElement from=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[contains(text(),'From')]")));
		 from.sendKeys("chennai");
		 //WebElement from = driver.findElement(By.id("src"));
		 from.click();
		 from.sendKeys("Chenni");
		 
		 sleeping(2000);
		
	}
}

