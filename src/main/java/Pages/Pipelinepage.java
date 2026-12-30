package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import DriverFactory.driverFactory;
import junit.framework.Assert;
import utilities.Elementutils;

public class Pipelinepage {
	
		public WebDriver driver;

		public Pipelinepage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);

		}
		
		private Elementutils utils;
		private By pipeline=By.xpath("//span[text()='Pipeline Kanban']");
		private By Vpipelineicon =By.xpath("//a[@title='Pipeline Kanban']");
		private By clicknewdealbtn=By.xpath("//span[text()='New Deal']");
		private By Vsalespipelinekanban=By.xpath("//h1[text()='Sales Pipeline Kanban']");
		private By customerfield=By.xpath("//select[@name='customerId']");
		private By dealname=By.xpath("//input[@name=\"dealName\"]");
		private By dealvalue=By.xpath("//input[@name='dealValue']");
		private By stageselect=By.xpath("//select[@name='stage']");
		private By probability=By.xpath("//input[@placeholder='Enter probability']");
		private By date=By.xpath("//input[@name='expectedCloseDate']");
		private By notes=By.xpath("//textarea[@placeholder=\"Add notes\"]");
		private By cancel=By.xpath("//span[text()='Cancel']");	
		private By savebtn=By.xpath("//button[text()='Save Deal']");
		private By customererror=By.xpath("//p[text()='Customer is required']");
		private By dealnameerror=By.xpath("//p[text()='Deal Name * is required']");
		private By expecteddateerror=By.xpath("//p[contains(text(),'Expected')]");
		private By dealvalueerror=By.xpath("//p[text()='Deal Value (₹)* is required']");
		
		
	public void verifypipeline() {
		Assert.assertTrue(driver.findElement(pipeline).isDisplayed());
	}
	
	public void customerfield() {
		Assert.assertTrue(driver.findElement(customerfield).isSelected());

	}

	public void redirectedpage() {
		Assert.assertTrue(driver.findElement(Vsalespipelinekanban).isDisplayed());

	}
	public void clickdeal() {
		utils.click(clicknewdealbtn);

	}
	
	public void entercustomername(String name) {
		utils.sendKeys(customerfield, name);

	}
	
	public void enterdealname(String dealfield) {
		utils.sendKeys(dealname, dealfield);

	}
	
	public void enterdealvalue(String dealvaluefield) {
		utils.sendKeys(dealvalue, dealvaluefield);

	}
	public void stage(String stagefield) {
		utils.sendKeys(stageselect, stagefield);
	}
	
	public void enterprabability(String probabilityfield) {
		utils.sendKeys(probability, probabilityfield);
	}
	
	public void enterclosedate(String closedatefield) {
		utils.sendKeys(date, closedatefield);
	}
	
	public void enternotes(String notesfield) {
		utils.sendKeys(date, notesfield);
	}
	public void clicksavebtn() {
		utils.click(savebtn);

	}
	public void Resultvalidation(String expected) {
		switch (expected) {
		case "Customer is required":
			String actual = utils.getText(customererror);
			Assert.assertEquals("Customer is required", actual);
			System.out.println(actual);
			break;

		case "Deal Name * is required":
			String actual2 = utils.getText(dealnameerror);
			Assert.assertEquals("Deal Name * is required", actual2);
			System.out.println(actual2);
			break;
		case "Expected Close Date is required":
			String actual3 = utils.getText(expecteddateerror);
			Assert.assertEquals("Expected Close Date is required", actual3);
			System.out.println(actual3);
			break;
		case "Deal Value (₹)* is required":
			String actual4 = utils.getText(dealvalueerror);
			Assert.assertEquals("Deal Value (₹)* is required", actual4);
			System.out.println(actual4);
			break;
		case "successfully":
			Assert.assertTrue(driver.findElement(Vsalespipelinekanban).isDisplayed());
			break;	
	}
	
	
		

	}
}


