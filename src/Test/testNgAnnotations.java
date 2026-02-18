package Test;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class testNgAnnotations {
	
	@Test
	public void test1()
	{
		System.out.println("Hi Prashant");
	}
	
	@BeforeTest
	public void before()
	{
		System.out.println("before test");
	}

	@AfterTest
	public void after()
	{
		System.out.println("after test");
	}
	
	@BeforeSuite
	public void beforeSuit()
	{
		System.out.println("before Suit");
	}

	@AfterMethod
	public void afterMethod()
	{
		System.out.println("after Method");
	}
	
	@BeforeMethod
	public void beforeMethod()
	{
		System.out.println("before Method");
	}

	@AfterSuite
	public void afterSuit()
	{
		System.out.println("after Suit");
	}
	
	@Test //(groups = {"Smoke"})  
	public void raj()
	{
		System.out.println("in raj class");
	}
	
	@Test (dependsOnMethods = {"raj"})
	public void class12()
	{
		System.out.println("in 12 class");
	}
}
