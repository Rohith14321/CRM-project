package stepDefinition;

import java.sql.DriverManager;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import DriverFactory.driverFactory;
import Pages.Dashboard;
import Pages.Loginpage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import utilities.ConfigReader;

public class Dashboardsteps {
	WebDriver driver= driverFactory.getDriver();
    Dashboard page=new Dashboard(driver);
    Loginpage lp=new Loginpage(driver);
//	WebDriver driver= driverFactory.getDriver();
//	ConfigReader config = new ConfigReader();
//	Dashboard = new Dashboard(driver);
//	Loginpage lp=new Loginpage(driver);
    @Given("user launches_the_crm_website_and_login")
    public void user_launches_the_crm_website_and_login() {
    	Assert.assertEquals(driver.getTitle(), "crm-sales-panel");
    	lp.validlogin();
    }
	@Then("user validates the dashboard module is redirected")
	public void user_validates_the_dashboard_module_is_redirected() throws InterruptedException {
	    
		page.dashboardvalidation();
	}
	@Then("user validates closed one revenue")
	public void user_validates_closed_one_revenue() {
	    page.closeownvalidattion();
	}
	@Then("user validates active pipeline values")
	public void user_validates_active_pipeline_values() {
	    page.activepipelinevali();
	}
	@Then("user validates win rate")
	public void user_validates_win_rate() {
	   page.winratevali();
	}
	@Then("user validates Avg Sales Cycle")
	public void user_validates_avg_sales_cycle() {
		page.avgsalesratevali();
	    
	}
	@Then("user validates Yearly Revenue Trend vs Target")
	public void user_validates_yearly_revenue_trend_vs_target() {
	    page.trendvstargetvali();
	}
	@Then("user validates Pipeline Value by Stage")
	public void user_validates_pipeline_value_by_stage() {
	    page.pipelinevaluevali();
	}
	@Then("user click Kanban element")
	public void user_click_kanban_element() {
		page.kanbanclick();
	    
	}
	@Then("user validates the redirected kanban page")
	public void user_validates_the_redirected_kanban_page() {
	    page.redirectedkanbanvali();
	}
	@Then("user validates Top AI High-Intent Leads")
	public void user_validates_top_ai_high_intent_leads() {
	    page.Topaivali();
	}
	@Then("user clicks View All button")
	public void user_clicks_view_all_button() {
	    page.viewallclick();
	}
	@Then("user validates the redirected All button page")
	public void user_validates_the_redirected_all_button_page() {
	   page.viewallredirectedvali();
	}
	@Then("user validates Actionable Tasks Today")
	public void user_validates_actionable_tasks_today() {
	    page.actionbletask();
	}
	@Then("user clicks Tasks Hub")
	public void user_clicks_tasks_hub() {
		page.taskbtnclick();
	    
	}
	@Then("user validates the redirected Tasks hub page")
	public void user_validates_the_redirected_tasks_hub_page() {
	    page.redirectedtaskhubpg();
	}

}
