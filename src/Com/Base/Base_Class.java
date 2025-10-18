package Com.Base;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.devtools.idealized.Javascript;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

public class Base_Class {
	public static WebDriver driver;
	
	public  static void browserhandle_notify() {
		Map <String,Object> prefs=new HashMap<String,Object>();
		prefs.put("profile.default_content_setting_values.notifications",2);
		ChromeOptions options = new ChromeOptions();
		options.setExperimentalOption("prefs", prefs);
		
		driver=new ChromeDriver(options);
	}
	
	
	          //****Browser Launch****//
	
	public static void browserLaunch(String browser) {
		
		if(browser.equalsIgnoreCase("Chrome")) {
			 driver = new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("Edge")) {
			driver=new EdgeDriver();
		}
		
		else if(browser.equalsIgnoreCase("Firefox")) {
			driver=new FirefoxDriver();
		}
		driver.manage().window().maximize();
		
	}
	
	              //****Methods****//
	
	//get func
	public static void get(String url) {
		driver.get(url);
		
	}
	
	//maximize func
	
	public static void maximum() {
		driver.manage().window().maximize();
	}
	
	//get Title func
	
	public static void gettingTitle() {
		String title=driver.getTitle();
		System.out.println("Title: "+title);
	}
	
	//get current url
	
	public static void getcurrentUrl() {
		
		String current_Url = driver.getCurrentUrl();
		System.out.println("Current URL: "+current_Url);
	}
	
	//getText
	
	public static void gettext(WebElement name) {
		String text = name.getText();
		System.out.println(text);
		
	}
	
	//getAttribute
	
	public static void attribute(WebElement name,String value) {
		String out= name.getAttribute(value);
		System.out.println("Attribute value: "+out);
		
	}
	
	               //****navigations****//
	
	public static void navigateTo (String url) {
		driver.navigate().to(url);
	}
	
	public static void navigateforward() {
		driver.navigate().forward();
	}
	
	public static void navigateback() {
		driver.navigate().back();
	}
	
	public static void refreshing() {
		driver.navigate().refresh();
	}	
	
	               //****screenshot****//
	
	public static void screenshot(String name) throws IOException {
		TakesScreenshot ss = (TakesScreenshot)driver;
		File crp = ss.getScreenshotAs(OutputType.FILE);
		File strp = new File("C:\\Users\\guru siri\\eclipse-workspace\\S185_selenium\\screenshotfile\\"+name+".png");
        FileHandler.copy(crp,strp);	
	}
	
	                //****checking format****//
	
	public static void enabled(WebElement checkbox) {
		boolean status = checkbox.isEnabled();
		System.out.println("Enabled Status: "+status);
	}
	
	public static void selected(WebElement checkbox) {
		boolean status = checkbox.isSelected();
		System.out.println("Selected Status: "+status);
	}
	
	public static void display(WebElement disp) {
		boolean status = disp.isDisplayed();
	}
	
	                //****Wait methods****//
	
	public static void sleeping(int num) throws InterruptedException {
			Thread.sleep(num);
	}
	
	public static void impwaiting(int sec) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(sec));
		
	}
	

	
	                //****Elements****//
	
	//sendkeys
	public static void passvalues(WebElement element,String name ) {
	 element.sendKeys(name);
		
	}
	
	//click
	public static void clicking(WebElement name) {
		name.click();				
	}
	
	//clear
	
	public static void clearing(WebElement element) {
		element.clear();
	}
	//close
	public static void closeing() {
		driver.close();
	}
	
	//quit
	public static void terminating() {
		driver.quit();
	}
	
                   //****Actions Method****//
	
	 
	public static void mousehover(WebElement element) {
		Actions act = new Actions(driver);
		act.moveToElement(element).perform();	 
	}
	
	public static void rightclick(WebElement element) {
		Actions act = new Actions(driver);
		act.contextClick(element).perform();
	}
	
	public static void doubleclick(WebElement element) {
		Actions act = new Actions(driver);
		act.doubleClick(element).perform();
	}
	public static void dragdrop(WebElement drag,WebElement drop) {
		Actions act = new Actions(driver);
		act.dragAndDrop(drag, drop).perform();
		
	}
	public static void slideraction(WebElement element,int x,int y) {
		Actions act = new Actions(driver);
		act.dragAndDropBy(element, x, y).perform();
		
	}
	
	                //****key board actions****//
	
	public static void enterkey() {
		Actions act = new Actions(driver);
		act.keyDown(Keys.ENTER).keyUp(Keys.ENTER).perform();
	}
	
	public static void tabkey() {
		Actions act = new Actions(driver);
		act.keyDown(Keys.TAB).keyUp(Keys.TAB).perform();
	}
	
	public static void shiftkey() {
		Actions act = new Actions(driver);
		act.keyDown(Keys.SHIFT).keyUp(Keys.SHIFT).perform();
	}
	
	public static void arrowup() {
		Actions act = new Actions(driver);
		act.keyDown(Keys.ARROW_UP).keyUp(Keys.ARROW_UP).perform();
	}
	
	public static void arrowdown() {
		Actions act = new Actions(driver);
		act.keyDown(Keys.ARROW_DOWN).keyUp(Keys.ARROW_DOWN).perform();
	}
	
	public static void arrowright() {
		Actions act = new Actions(driver);
		act.keyDown(Keys.ARROW_RIGHT).keyUp(Keys.ARROW_RIGHT).perform();
	}
	
	public static void arrowleft() {
		Actions act = new Actions(driver);
		act.keyDown(Keys.ARROW_LEFT).keyUp(Keys.ARROW_LEFT).perform();
	}
	
	public static void copying() {
		Actions act = new Actions(driver);
		act.keyDown(Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL).perform();
	}
	
	public static void selectingtext() {
		Actions act = new Actions(driver);
		act.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).perform();
	}
	
	public static void pasteing() {
		Actions act = new Actions(driver);
		act.keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).perform();
	}
	
	               //****java Script****
	public static void javascriptclick(WebElement button) {
		JavascriptExecutor js = ((JavascriptExecutor)driver);
		js.executeScript("arguments[0].click();",button);
	}
	
	public static void javascriptvalue(WebElement element,String information) {
		JavascriptExecutor js = ((JavascriptExecutor)driver);
		js.executeScript("arguments[0].value='"+information+"';",element);
	}
	
	             //****Scrolling****
	public static void scrollbypixel(int x,int y) {
		JavascriptExecutor js = ((JavascriptExecutor)driver);
		js.executeScript("window.scrollBy("+x,y+")","");
		System.out.println(js.executeScript("return window.pageYOffset;"));
	}
	
	public static void scrollintoview(WebElement element) {
		JavascriptExecutor js = ((JavascriptExecutor)driver);
		js.executeScript("arguments[0].scrollIntoView(true);",element);
		System.out.println(js.executeScript("return window.pageYOffset;"));
	}
	public static void scrollend() {
		JavascriptExecutor js = ((JavascriptExecutor)driver);
		js.executeScript("window.scrollTo(0,document.body.scrollHeight)","");
		System.out.println(js.executeScript("return window.pageYOffset;"));
	}
	public static void zoom(int num) {
		JavascriptExecutor js = ((JavascriptExecutor)driver);
		js.executeScript("window.scrollBy(document.body.style.zoom='"+num+"%'");
	}
	
	          //****frame****//
	
	public static void switchframe(WebElement element) {
		driver.switchTo().frame(element);
	}
	public static void switchframeindex(int num) {
		driver.switchTo().frame(num);
	}
	public static void switchframeid(String id) {
		driver.switchTo().frame(id);
	}
	public static void switchframename(String name) {
		driver.switchTo().frame(name);
	}
	
	//exit frame
	public static void switchtodefault() {
		driver.switchTo().defaultContent();
	}
	public static void switchtoparent() {
		driver.switchTo().parentFrame();
	}
	
	             //****window handling****
	
	public static void windowhandle() {
		String windowHandleid = driver.getWindowHandle();
		System.out.println(windowHandleid);
	}
	public static void  windowhandles() throws InterruptedException {
		Set<String> windowHandlesid= driver.getWindowHandles();
		Thread.sleep(2000);
		System.out.println("All Window id's: "+ windowHandlesid);
		Thread.sleep(2000);
		System.out.println("All Window Titles: "+driver.getTitle());
	}
			
	public static void switchwindow(int index) {
		Set<String> windowHandlesid= driver.getWindowHandles();
		List<String> list = new ArrayList<String>(windowHandlesid);
		String selectedwindow = list.get(index);
		
	    String str = driver.switchTo().window(selectedwindow).getTitle();
	    System.out.println(str);
	    
	}
	
	            //****DROP DOWN****//
    
    public static void selectByVisisbleText(WebElement element,String text) {
	    Select select = new Select(element);
	    select.selectByVisibleText(text);
    }
    public static void selectByValue(WebElement element,String value) {
	    Select select = new Select(element);
	    select.selectByValue(value);
    }
    public static void selectByIndex(WebElement element,int index) {
	    Select select = new Select(element);
	    select.selectByIndex(index);
    }
 
               //****Alerts****//
    public static void alertaccept() {
	    driver.switchTo().alert().accept();
    }
    
    public static void alertdimiss() {
	    driver.switchTo().alert().dismiss();
    }
    public static void promptalert(String name) {
	    Alert alert= driver.switchTo().alert();
	    alert.sendKeys(name);
	    alert.accept();
	    System.out.println("prompt alert: "+alert.getText());
    }
    
  
    
    
    
    
    
    
    
    
    
    
    
 }

