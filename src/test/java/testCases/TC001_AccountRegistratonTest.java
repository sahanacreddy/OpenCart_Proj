package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;


public class TC001_AccountRegistratonTest extends BaseClass{
	
	
	@Test(groups={"Regression","Master"})
	public void verify_account_registration() {
		
		
		logger.info("********** Starting TC001_AccountRegistratonTest ***************");
		try {
		HomePage hp = new HomePage(driver);
		hp.clickMyAccount();
		logger.info("Clicked on My Account Link");
		
		hp.clickRegister();
		logger.info("Clicked on Register Link");
		
		AccountRegistrationPage regpage = new AccountRegistrationPage(driver);
		
		
		logger.info("Providing customer details");
		regpage.setFirstName(randomString().toUpperCase());
		regpage.setLastName(randomString().toUpperCase());
		regpage.setEmail(randomString()+"@gmail.com");
		regpage.setTelePhone(randomNumber());
		
		String password = randomAlphaNumeric();
		
		
		regpage.setPassword(password);
		regpage.setConfirmPassword(password);
		
		
		regpage.setPrivacyPolicy();
		regpage.clickContinue();
		
		logger.info("Validating expected message");
		String confirmationmsg = regpage.getConfirmationMsg();

		if(confirmationmsg.equals("Your Account Has Been Created!")) {
			Assert.assertTrue(true);
		}
		else {
			logger.error("Test Failed...");
			logger.debug("Debug logs...");
			Assert.assertTrue(false);
		}
        
}
	
	catch(Exception e) {
		
		Assert.fail();
	}
		logger.info("****** Finished *******");
	}
	
}
	