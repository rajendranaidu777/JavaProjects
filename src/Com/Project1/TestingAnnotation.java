package Com.Project1;


import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import Com.Base.Base_Class;
import Com.Pom.LoginPage;

public class TestingAnnotation extends Base_Class {
	@BeforeSuite
	public void before_Suit(){
		//its verify the testcases before execution
		System.out.println("property of webdriver");
	}
	@BeforeTest
	public void before_Test() {
		//Launching browser
		browserLaunch("Chrome");
	}
	@BeforeClass
	public void before_Class() {
		//get the url
		get("https://adactinhotelapp.com/");
	}
	@BeforeMethod
	public void before_Method() {
		//login Information
		LoginPage lp=new LoginPage();
		passvalues(lp.getusername(),"engineeringcollege");
		passvalues(lp.getPassword(),"password123");
		clicking(lp.getLogin());
	}
    @Test
	public void test() {
		System.out.println("test the test cases");
	}
    @AfterMethod
	public void after_Method() {
		System.out.println("after method");
	}
	@AfterClass
	public void after_Class() {
		System.out.println("After class");
	}
	@AfterTest
	public void after_Test() {
		System.out.println("afer test");
		terminating();
	}
	@AfterSuite
	public void after_Suite() {
		System.out.println("vrify and close suite");
	}
}
