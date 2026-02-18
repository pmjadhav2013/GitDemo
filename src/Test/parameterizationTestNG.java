package Test;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;



public class parameterizationTestNG {

	@Test  
	public void abc1()
	{
		System.out.println("in abc1 class");
	}
	
	@Test 
	public void abc12()
	{
		System.out.println("in abc12 class");
	}
	
	@Parameters({"URL", "key"})
	@Test  
	public void abc13(String urlname, String key1)
	{
		System.out.println("in abc13 class");
		System.out.println("key is :" + key1);
		System.out.println("URL from XML file is :" + urlname);
	}
}
