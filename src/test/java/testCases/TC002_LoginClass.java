package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;

public class TC002_LoginClass extends BaseClass {

	@Test(groups= {"Sanity","Master"})
	public void verify_test() {
		logger.info("*********Starting Login Test***********");
		
		try {
		//HomePage
		HomePage hp= new HomePage(driver);
		hp.clickMyAccount();
		hp.clickLogin();	
		
		
		//LoginPage
		LoginPage lp=new LoginPage(driver);
		lp.setEmail(p.getProperty("email"));
		lp.setPassword(p.getProperty("password"));
		lp.clickLogin();
		
		//MyAccount
		MyAccountPage macc = new MyAccountPage(driver);
		boolean targetPage = macc.isMyAccountPageExists();
		
		Assert.assertTrue(targetPage);
	}
	catch(Exception e) {
		Assert.fail();
	}

		logger.info("**************** Finished TC_001 LoginTest ******************");
}

}