package Com.Pom;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Com.Base.Base_Class;

public class LoginPage extends Base_Class {
	
	public LoginPage() {
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(xpath="//a[text()='New User Register Here']")
	private WebElement newregister;
	
    @FindBy(name="username")
	private WebElement regname;
    
    @FindBy(name="password")
    private WebElement regpassword;
    
    @FindBy(xpath="//input[@name='re_password']")
	private WebElement confpassword;
	
    @FindBy(xpath="//input[@name='full_name']")
    private WebElement fullname;
    
    @FindBy(xpath="//input[@type='checkbox']")
    private WebElement checkbox;
    
    @FindBy(xpath="//input[@type='submit']")
    private WebElement submit;
   
    @FindBy(xpath="//input[@name='email_add']")
    private WebElement regmail;
    
    @FindBy(xpath="//input[@id='username']")
	private WebElement username;
	
	@FindBy(xpath="//input[@id='password']")
	private WebElement password;
	
	@FindBy(id="//input[@id='login']")
	private WebElement login;
	
	
	public WebElement getRegname() {
		return regname;
	}

	public WebElement getRegpassword() {
		return regpassword;
	}

	public WebElement getConfpassword() {
		return confpassword;
	}

	public WebElement getFullname() {
		return fullname;
	}

	public WebElement getCheckbox() {
		return checkbox;
	}

	public WebElement getSubmit() {
		return submit;
	}

	public WebElement getRegmail() {
		return regmail;
	}

	public WebElement getusername() {
		return username;
	}

	public WebElement getPassword() {
		return password;
	}

	public WebElement getLogin() {
		return login;
	}
	
	public WebElement getNewregister() {
		return newregister;
	}
	
	
	

}
