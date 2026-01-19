package stepDefinitions;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.InputEvent;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import cucumberproject.HomePage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Search {
	WebDriver driver;
	HomePage homePage;

	@Given("user navigate to Cleartrip home page")
	public void navigateToCleartrip() throws InterruptedException, AWTException  {
		driver = new ChromeDriver();
		driver.get("https://www.cleartrip.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(40));
		homePage = new HomePage(driver);
	    Thread.sleep(3000);
	    Robot robot = new Robot();
	    robot.mouseMove(1109, 275);
		Thread.sleep(1000);
		robot.mousePress(InputEvent.BUTTON1_DOWN_MASK);
		robot.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);
	}

	@When("^user enter (.*) and (.*)$")
	public void enterDetails(String origin, String destination) throws InterruptedException {
		homePage.enterLocation(origin, destination);
		Thread.sleep(2000);

	}

	@And("user select a departure date")
	public void enterDate() throws InterruptedException {
		homePage.enterDate1();
		Thread.sleep(2000);
		homePage.enterDate2();
		Thread.sleep(1000);
	}

	@And("user click on the search button")
	public void clickSearch() throws InterruptedException {
		Thread.sleep(1000);
		homePage.clickSearch();
	}

	@Then("user should see available flight results")
	public void result() throws InterruptedException {
		Thread.sleep(500);
		homePage.printTitle();

		driver.close();
		driver.quit();
	}

}
