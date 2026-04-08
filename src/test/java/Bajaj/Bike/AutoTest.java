package Bajaj.Bike;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import bajaUtility.Base;

public class AutoTest {
	public WebDriver driver;
	public BajajMainPage bajajMainPage;

	@BeforeTest
	public void engineStart() 
	{
		Base.setupPro();
		Base.report();
		driver = Base.browserStart();
    //    System.out.println("Browser is started");
	}

	@Test
	public void start() {
		Base.reprt.createTest("start ");
		bajajMainPage = new BajajMainPage(driver);
		bajajMainPage.subsribeFrame();
		driver.navigate().refresh();
		bajajMainPage.cookieDisclaimer();
		driver.navigate().refresh();
		bajajMainPage.enquireBoard();
		bajajMainPage.move();
		bajajMainPage.searchBike();
//		Base.browserStop();
		Base.reprt.flush();
	}

    @Test
    public void crawling() {
        Base.reprt.createTest("start ");
        bajajMainPage = new BajajMainPage(driver);
        bajajMainPage.clickMotorcyclesMenu();
        bajajMainPage.clickBajajFreedomMenu();
        bajajMainPage.clickDiscBreakerMenu();
        bajajMainPage.clickDrumBreakerMenu();
        bajajMainPage.clickPulsarMenu();
        bajajMainPage.clickDominarMenu();
        bajajMainPage.clickAvengerMenu();
        bajajMainPage.clickPlatinaMenu();
        bajajMainPage.clickCTMenu();

        Base.reprt.flush();
    }


    @AfterTest
	public void browserStopTest()
	{
		// Base is a utility class, no need to instantiate it
		 Base.browserStop(); // is already called in the test method


	}
}
