package coreJavaForFramework;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class PS {

	// methods, variables
	@BeforeMethod
	public void beforeRun(){
		System.out.println("Run me first");
	}
		
	public void doThis()
	{
		System.out.println("I am in doThis");
	}
}
