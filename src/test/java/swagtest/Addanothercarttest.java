package swagtest;

import org.testng.annotations.Test;

import basepackage.Demoswagbase;

public class Addanothercarttest  extends Demoswagbase {
	
	
	@Test
	
	public void addpage() throws Exception {
		
		addanthr.addct();
		addanthr.navcart();
		addanthr.remvcrt();
		addanthr.backthome();
	}

}
