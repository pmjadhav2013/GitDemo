package coreJavaForFramework;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class PS1 extends PS {

	
	@Test
	public void testRun()
	{
		PS2 ps2 = new PS2(3);
		doThis();
		int a=3;
		System.out.println(ps2.increment());
		System.out.println(ps2.decrement());
		//
		System.out.println(ps2.multiplyThree());
		System.out.println(ps2.multiplyTwo());
	}

}
