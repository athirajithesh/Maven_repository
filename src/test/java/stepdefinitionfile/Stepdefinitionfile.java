package stepdefinitionfile;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Stepdefinitionfile {
	WebDriver driver;
	@Given("user is on Login page")
	public void user_is_on_login_page() {
	    driver = new ChromeDriver();
	    driver.get("https://practicetestautomation.com/practice-test-login/");
	}

	@When("user enters username {string} and password {string}")
	public void user_enters_username_and_password(String username, String pwd) {
	    driver.findElement(By.id("username")).sendKeys(username);
	    driver.findElement(By.id("password")).sendKeys(pwd);
	}

	@When("user clicks on Submit button")
	public void user_clicks_on_submit_button() {
	    driver.findElement(By.id("submit")).click();
	}

	@Then("user is navigated to a new page")
	public void user_is_navigated_to_a_new_page() {
	   System.out.println("Logged In Successfully!!");
	}
}
