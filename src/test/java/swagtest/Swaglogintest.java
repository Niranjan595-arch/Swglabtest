package swagtest;

import org.testng.annotations.Test;

import basepackage.Demoswagbase;

public class Swaglogintest  extends Demoswagbase{
	

	@Test
	
	public void codeopen() throws Exception  {
		
		loginobject.loginopen("visual_user", "secret_sauce");
		loginobject.loginclick();
		
		
		 
		
		

		
		
		
		
	}

}
