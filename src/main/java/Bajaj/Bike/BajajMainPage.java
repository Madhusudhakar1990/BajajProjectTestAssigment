package Bajaj.Bike;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import bajaUtility.Base;

public class BajajMainPage extends Base 
{
	public WebDriver driver;
	
	public BajajMainPage(WebDriver driver) 
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//a[@class='closebtn']")
	WebElement closeButton;
	
	@FindBy(xpath = "//a[text()='I Understand']")
	WebElement cookie;
	
	@FindBy(xpath = "//span[@class='disclaimer']")
	WebElement disclaimer;
	
	@FindBy(xpath = "//div[text()='News & Media']")
	WebElement newsMedia;
	
	@FindBy(xpath="//span[@class='cascade-slider_arrow cascade-slider_arrow-right']")
	WebElement rightArrow;
	
	@FindBy(xpath="//span[@class='cascade-slider_arrow cascade-slider_arrow-left']")
	WebElement leftArrow;

    @FindBy(xpath = "//a[text()='Motorcycles']")
    WebElement motorcycleMenu;
    @FindBy(xpath = "//a[text()='Bajaj Freedom']")
    WebElement bajajFreedomMenu;
    @FindBy(xpath = "//a[text()='DiscBreaker']")
    WebElement discBreakerMenu;
    @FindBy(xpath = "//a[text()='DrumBreaker']")
    WebElement drumBreakerMenu;
    @FindBy(xpath = "//a[text()='Pulsar']")
    WebElement pulsarMenu;
    @FindBy(xpath = "//a[text()='Dominar']")
    WebElement dominarMenu;
    @FindBy(xpath = "//a[text()='Avenger']")
    WebElement avengerMenu;
    @FindBy(xpath = "//a[text()='Platina']")
    WebElement platinaMenu;
    @FindBy(xpath = "//a[text()='CT']")
    WebElement ct100Menu;
    
//    WebElement cookie;
//    @FindBy(xpath = "//a[text()='I Understand']")
//    WebElement cookie;
//    @FindBy(xpath = "//a[text()='I Understand']")
//    WebElement cookie;
	
	/**
	 * Handles the subscribe frame by switching to iframe, 
	 * finding the deny button and clicking it with wait
	 */
	public void subsribeFrame() {
		try {
			driver.switchTo().frame("webpush-onsite");
			WebElement box = driver.findElement(By.className("wrapper"));
			WebElement denyButton = box.findElement(By.id("deny"));
			
			// Wait for the deny button to be clickable before clicking
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.elementToBeClickable(denyButton));
			denyButton.click();
		} catch (Exception e) {
			// If frame doesn't exist or button not found, continue
			System.out.println("Subscribe frame not found or already handled: " + e.getMessage());
		}
	}

	/**
	 * Clicks the cookie disclaimer button
	 */
	public void cookieDisclaimer() {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.elementToBeClickable(cookie));
			cookie.click();
		} catch (Exception e) {
			System.out.println("Cookie disclaimer button not clickable: " + e.getMessage());
		}
	}

	/**
	 * Closes the enquiry board/popup
	 */
	public void enquireBoard() {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.elementToBeClickable(closeButton));
			closeButton.click();
		} catch (Exception e) {
			System.out.println("Close button not clickable: " + e.getMessage());
		}
	}

	/**
	 * Moves to disclaimer and news media elements
	 */
	public void move() {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOf(disclaimer));
			
			Base.moveTo(disclaimer);
			
			wait.until(ExpectedConditions.visibilityOf(newsMedia));
			ac.moveToElement(newsMedia).build().perform();
			
			// Sleep for the page to settle
			sleep(5000);
		} catch (Exception e) {
			System.out.println("Error in move method: " + e.getMessage());
		}
	}

	/**
	 * Searches for bikes by clicking arrows in carousel
	 */
	public void searchBike() {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			
			// Click right arrow and wait
			wait.until(ExpectedConditions.elementToBeClickable(rightArrow));
			rightArrow.click();
			sleep(500);
			
			// Click right arrow again
			rightArrow.click();
			sleep(500);
			
			// Click left arrow
			leftArrow.click();
			sleep(500);
			
			// Click right arrow
			rightArrow.click();
			sleep(500);
			
			// Click right arrow again
			rightArrow.click();
			sleep(500);
			
			// Click left arrow
			leftArrow.click();
		} catch (Exception e) {
			System.out.println("Error in searchBike method: " + e.getMessage());
		}
	}

	/**
	 * Helper method to handle Thread.sleep safely
	 * @param milliseconds - time to sleep
	 */
	private void sleep(long milliseconds) {
		try {
			Thread.sleep(milliseconds);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}

	/**
	 * Generic method to click on any menu element with proper wait
	 * @param menuElement - the WebElement to click
	 * @param menuName - name of the menu for logging purposes
	 */
	public void clickMenuItem(WebElement menuElement, String menuName) {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.elementToBeClickable(menuElement));
			menuElement.click();
			System.out.println("Successfully clicked on " + menuName + " menu");
			sleep(1000); // Brief pause after clicking
		} catch (Exception e) {
			System.out.println("Error clicking on " + menuName + " menu: " + e.getMessage());
		}
	}

	/**
	 * Clicks on the Motorcycles menu
	 */
	public void clickMotorcyclesMenu() {
		clickMenuItem(motorcycleMenu, "Motorcycles");
	}

	/**
	 * Clicks on the Bajaj Freedom menu
	 */
	public void clickBajajFreedomMenu() {
		clickMenuItem(bajajFreedomMenu, "Bajaj Freedom");
	}

	/**
	 * Clicks on the DiscBreaker menu
	 */
	public void clickDiscBreakerMenu() {
		clickMenuItem(discBreakerMenu, "DiscBreaker");
	}

	/**
	 * Clicks on the DrumBreaker menu
	 */
	public void clickDrumBreakerMenu() {
		clickMenuItem(drumBreakerMenu, "DrumBreaker");
	}

	/**
	 * Clicks on the Pulsar menu
	 */
	public void clickPulsarMenu() {
		clickMenuItem(pulsarMenu, "Pulsar");
	}

	/**
	 * Clicks on the Dominar menu
	 */
	public void clickDominarMenu() {
		clickMenuItem(dominarMenu, "Dominar");
	}

	/**
	 * Clicks on the Avenger menu
	 */
	public void clickAvengerMenu() {
		clickMenuItem(avengerMenu, "Avenger");
	}

	/**
	 * Clicks on the Platina menu
	 */
	public void clickPlatinaMenu() {
		clickMenuItem(platinaMenu, "Platina");
	}

	/**
	 * Clicks on the CT menu
	 */
	public void clickCTMenu() {
		clickMenuItem(ct100Menu, "CT");
	}

}
