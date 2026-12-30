package stepDefinition;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import DriverFactory.driverFactory;
import Pages.Loginpage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {
	WebDriver driver= driverFactory.getDriver();
Loginpage page=new Loginpage(driver);

@Given("user launches the CRM website")
public void user_launches_the_crm_website() {
	Assert.assertEquals(driver.getTitle(), "crm-sales-panel");
	
}
@Then("user validates login page")
public void user_validates_login_page() {
	Assert.assertTrue(page.isLoginpageDisplayed(),"LoginPage is not displayed");
}
@When("user enters the {string} in emailfield")
public void user_enters_the_in_emailfield(String string) {
    page.EnterUsername(string);
}
@When("user enters the  {string} in passwordfield")
public void user_enters_the_in_passwordfield(String string) {
    page.EnterPassword(string);
}
@When("user clicks the login buttonProducts")
public void user_clicks_the_login_button_products() {
    page.ClickLogin();
}
@Then("user validates redirected page {string}")
public void user_validates_redirected_page(String expected) {
	page.validation(expected);
	
	

}
}


