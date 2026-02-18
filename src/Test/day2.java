package Test;

import org.testng.annotations.Test;

public class day2 {
	@Test  (priority = 10)
	public void class2()
	{
		System.out.println("in second class");
	}
	
	@Test  (priority = 10)
	public void raj()
	{
		System.out.println("in raj class");
	}
	
	@Test  (priority = 1)
	public void class12()
	{
		System.out.println("in 12 class");
	}
}
