package Bajaj.Bike;


import bajaUtility.Base;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

public class BajajDomTest {
	public WebDriver driver;
	public BajajMainPage bajajMainPage;
	public BajajDominor bajajDominor;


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
        bajajDominor = new BajajDominor(driver);
        bajajDominor.pulsarDom400();
		Base.reprt.flush();

	}

    @Test(dependsOnMethods = { "engineStart" })
    public void pulsarDom250() {

        Base.reprt.createTest("pulsarNs400");
        bajajDominor = new BajajDominor(driver);
        bajajDominor.pulsarDom250();
        bajajDominor.color();
        Base.reprt.flush();

    }

	@Test(dependsOnMethods = { "pulsarNs400" })
	public void colorCheck()
	{
		Base.reprt.createTest("colorCheck");
		if (bajajDominor == null)
        {
            bajajDominor = new BajajDominor(driver);
		}
        bajajDominor.color();
		Base.reprt.flush();

	}
	
}
