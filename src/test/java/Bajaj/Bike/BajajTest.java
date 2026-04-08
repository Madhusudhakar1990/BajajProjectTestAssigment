package Bajaj.Bike;


import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import bajaUtility.Base;

public class BajajTest {
	public WebDriver driver;
	public BajajMainPage bajajMainPage;
	public BajajPulsarNS bajajPulsarNS;


	@Test
	public void engineStart() 
	{
		Base.setupPro();
		Base.reprt.createTest("engineStart");
		driver = Base.browserStart();
		Base.reprt.flush();
	}

	@Test(dependsOnMethods = { "engineStart" })
	public void pulsarNs400() {

		Base.reprt.createTest("pulsarNs400");
		bajajPulsarNS = new BajajPulsarNS(driver);
		bajajPulsarNS.pulsarNs400();
		Base.reprt.flush();

	}

    @Test(dependsOnMethods = { "engineStart" })
    public void pulsarNs200() {

        Base.reprt.createTest("pulsarNs400");
        bajajPulsarNS = new BajajPulsarNS(driver);
        bajajPulsarNS.pulsarNs200();
        bajajPulsarNS.color();
        Base.reprt.flush();

    }

	@Test(dependsOnMethods = { "pulsarNs400" })
	public void colorCheck()
	{
		Base.reprt.createTest("colorCheck");
		if (bajajPulsarNS == null)
        {
			bajajPulsarNS = new BajajPulsarNS(driver);
		}
        bajajPulsarNS.color();
		Base.reprt.flush();

	}
	
}
