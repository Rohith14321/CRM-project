package stepDefinition;

import org.testng.Assert;

import DriverFactory.driverFactory;
import Pages.Loginpage;
import Pages.Pipelinepage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class PipelineSteps {
	Pipelinepage pl = new Pipelinepage(driverFactory.getDriver());
	Loginpage page=new Loginpage(driverFactory.getDriver());
	@Given("user launches the CRM website and login")
	public void user_launches_the_crm_website_and_login() {
		//Assert.assertEquals(driver.getTitle(), "crm-sales-panel");
    	page.validlogin();
	}
	@Given("user clicks Pipeline kanban icon")
	public void user_clicks_pipeline_kanban_icon() {
	    pl.verifypipeline();
	}
	@Then("user validates pipeline kanban redirected page")
	public void user_validates_pipeline_kanban_redirected_page() {
	    pl.redirectedpage();
	}
	@Then("user clicks New deal buton")
	public void user_clicks_new_deal_buton() {
	    pl.clickdeal();
	}
	@Then("user selects customer {string}")
	public void user_selects_customer(String customer) {
	    pl.entercustomername(customer);
	}
	@Then("user enters deal name {string}")
	public void user_enters_deal_name(String deals) {
	    pl.enterdealname(deals);
	}
	
	@Then("user enters probability {string}")
	public void user_enters_probability(String prob) {
		pl.enterprabability(prob);
	    
	}
	@Then("user selects expected close date {string}")
	public void user_selects_expected_close_date(String expecteddate) {
	    pl.enterclosedate(expecteddate);
	}
	@Then("user enters notes {string}")
	public void user_enters_notes(String notes) {
	    pl.enternotes(notes);
	}
	@Then("user clicks save button")
	public void user_clicks_save_button() {
		pl.clicksavebtn();
	}    
	@Then("opportunity should be created {string}")
	public void opportunity_should_be_created(String result) {
		 pl.Resultvalidation(result);   
    }
	
}
	

