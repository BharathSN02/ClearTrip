package cucumberproject;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

	WebDriver driver;
	WebDriverWait wait;

	//@FindBy(xpath = "//*[@id=\"__next\"]/div/main/div/div/div/div[1]/div[1]/div/div[1]/div[2]/div/div[2]/div/div[1]/input")
	 @FindBy(xpath = "//input[@placeholder='Where from?']")
	WebElement originInput;
	
	 
	//@FindBy(xpath = "//*[@id=\"__next\"]/div/main/div/div/div/div[1]/div[1]/div/div[1]/div[2]/div/div[2]/div/div[1]/div[2]/ul/li/div")
	@FindBy(xpath = "//ul[contains(@class, 'airportList')]//li")
	List<WebElement> originInputDD;
	//WebElement originInputDD;
	
	
	//@FindBy(xpath = "//*[@id=\"__next\"]/div/main/div/div/div/div[1]/div[1]/div/div[1]/div[2]/div/div[2]/div/div[3]/input")
	 @FindBy(xpath = "//input[@placeholder='Where to?']")
	 WebElement destinationInput;

	//@FindBy(xpath = "//*[@id=\"__next\"]/div/main/div/div/div/div[1]/div[1]/div/div[1]/div[2]/div/div[2]/div/div[3]/div[2]/ul/li/div")
	@FindBy(xpath = "//ul[contains(@class, 'airportList')]//li")
	List<WebElement> destinationInputDD;
	 //WebElement destinationInputDD;
	
	@FindBy(xpath = "//*[@id=\"__next\"]/div/main/div/div/div/div[1]/div[1]/div/div[1]/div[2]/div/div[4]/div/div/div/div[1]/div[2]")
	WebElement dateInput1;

	@FindBy(xpath = "//*[@id=\"__next\"]/div/main/div/div/div/div[1]/div[1]/div/div[1]/div[2]/div/div[4]/div/div/div/div[4]/div[3]/div/div[2]/div[1]/div[3]/div[4]/div[5]/div/div")
	WebElement dateInput2;

	@FindBy(xpath = "//*[@id=\"__next\"]/div/main/div/div/div/div[1]/div[1]/div/div[1]/div[2]/div/div[7]/button/div/h4")
	WebElement searchButton;

	public HomePage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(40));
		PageFactory.initElements(driver, this);

	}

	public void enterLocation(String city1, String city2) throws InterruptedException {
		originInput.sendKeys(city1);
		Thread.sleep(500);
		//wait.until(ExpectedConditions.visibilityOf(originInputDD)).click();
		 wait.until(ExpectedConditions.visibilityOfAllElements(originInputDD));
		 if (!originInputDD.isEmpty()) {
			 originInputDD.get(0).click();
	        } 		
		
		Thread.sleep(500);
		destinationInput.sendKeys(city2);
		Thread.sleep(500);
		//wait.until(ExpectedConditions.visibilityOf(destinationInputDD)).click();
		 wait.until(ExpectedConditions.visibilityOfAllElements(destinationInputDD));
		 if (!destinationInputDD.isEmpty()) {
			 destinationInputDD.get(0).click();
	        } 		
		 
	}

	public void enterDate1() {
		dateInput1.click();
	}

	public void enterDate2() {
		dateInput2.click();
	}

	public void clickSearch() {
		searchButton.click();
	}

	public void printTitle() {
		List<WebElement> allTiles = driver.findElements(By.tagName("div"));

		for (WebElement tile : allTiles) {

			String text = tile.getText();

			if (tile.isDisplayed() && text.contains("Details")) {
				String title = text.split("\n")[0];
				System.out.println("Flight Result Found: " + title);
			}
		}
	}
}
