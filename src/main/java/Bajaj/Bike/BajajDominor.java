package Bajaj.Bike;

import bajaUtility.Base;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BajajDominor extends Base
{
	public WebDriver driver;

	public BajajDominor(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//[text()='Key Features']")
	WebElement keyFeature;
//	@FindBy(xpath="//div[@class='enquiryform enquirynow']/div/a")
    @FindBy(xpath = "//*[@id=\"colours\"]/div[1]/div/div/div[2]/div[1]/div[2]/div[1]")
	WebElement enquire;
	@FindBy(xpath="//ul[@class='exteriorColorPallet d-flex']/li[1]")
	WebElement black;
	@FindBy(xpath="//ul[@class='exteriorColorPallet d-flex']/li[2]")
	WebElement red;
	@FindBy(xpath="//ul[@class='exteriorColorPallet d-flex']/li[3]")
	WebElement white;
	@FindBy(xpath="//ul[@class='exteriorColorPallet d-flex']/li[4]")
	WebElement grey;

    @FindBy(xpath = "//text()='Exciting colour options']")
    WebElement domColor;

    @FindBy(xpath ="[//text()='VIEW ALL SPECIFICATIONS']")
    WebElement viewSpec;
	
	public  void pulsarDom400()
	{	
		driver.get("https://www.bajajauto.com/bikes/dominar/dominar-400");
		sleep(2000);
		
		// Scroll and click on enquire button
		scrollAndClick(domColor);
		sleep(2000);
		
		Base.moveTo(viewSpec, 1000,0);
		sleep(5000);
		
		Base.scrollwithJScript1500();
		sleep(2000);
		
		Base.scrollwithJScript3000();
	}

    public  void pulsarDom250()
    {
        driver.get("https://www.bajajauto.com/bikes/dominar/dominar-250");
        sleep(2000);

        // Scroll and click on enquire button
        scrollAndClick(domColor);
        sleep(2000);

        Base.moveTo(viewSpec, 1000,0);
        sleep(5000);

        Base.scrollwithJScript1500();
        sleep(2000);

        Base.scrollwithJScript3000();
    }


    /**
	 * Helper method to handle Thread.sleep safely
	 * @param milliseconds - time to sleep
	 */
	private void sleep(long milliseconds)
    {
		try
        {
			Thread.sleep(milliseconds);
		} catch (InterruptedException e)
        {
			Thread.currentThread().interrupt();
		}
	}

	/**
	 * Helper method to scroll to an element and click it
	 * @param element - the element to scroll to and click
	 */
	private void scrollAndClick(WebElement element) {
		try {
			// Scroll the element into view
			org.openqa.selenium.JavascriptExecutor js = (org.openqa.selenium.JavascriptExecutor) driver;
			js.executeScript("arguments[0].scrollIntoView(true);", element);
			sleep(1000);
			
			// Click the element
			element.click();
		} catch (Exception e) {
			System.out.println("Error scrolling and clicking element: " + e.getMessage());
		}
	}

	
	public void color() 
	{
//		black.click();
        scrollAndClick(black);
		sleep(2000);
		
//		red.click();
        scrollAndClick(red);
		sleep(2000);

//		white.click();
        scrollAndClick(white);
		sleep(2000);
		
//		grey.click();
        scrollAndClick(grey);
		sleep(2000);
	}
	
	
	
}
