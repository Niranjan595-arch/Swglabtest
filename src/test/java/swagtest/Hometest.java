package swagtest;

import org.testng.Assert;
import org.testng.annotations.Test;

import basepackage.Demoswagbase;

public class Hometest extends Demoswagbase {
	
	@Test
	
	public void opn() {
		
		
		
		String res=homeobjct.hoopen();
		System.out.println(res);
		String output=homeobjct.tite();
		String expectedresult="Swag Labs";
		Assert.assertEquals(expectedresult, output);;
			
	}

}
