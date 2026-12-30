package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import junit.framework.Assert;
import utilities.Elementutils;

public class Loginpage {


	private Elementutils utils;

	
    private By Email=By.xpath("//input[@placeholder='Enter email']");
    private By Password=By.xpath("//input[@placeholder='Enter password']");	
    private By Logbtn=By.xpath("//button[text()='Log In']");
    private By Vloginpage=By.xpath("//h2[text()='CRM System']");
    private By charlongerr=By.xpath("//p[contains(text(),'6 characters')]']");
    private By validationfailederr=By.xpath("//div[@id='22']");
    private By emptyemailerr=By.xpath("//p[text()='Email cannot be empty']");
    private By emptypaslerr=By.xpath("//p[text()='Password cannot be empty']");
    private By invalidpass=By.xpath("//p[text()='Password must be at least 6 characters long']");
    private By Vdashp=By.xpath("//span[text()='Dashboard']");
    private By Vdashpage=By.xpath("//p[text()='Real-time Pipeline Sync']");
    private By Vtopai=By.xpath("(//h2[@class='text-xl font-bold t-color-5'])[1]");
    private By Vacttaskeleent=By.xpath("(//h2[@class='text-xl font-bold t-color-5'])[2]");
    private By Vcloswon =By.xpath("//div[text()='Closed Won Revenue']");
    private By Vactpip=By.xpath("//div[text()='Active Pipeline Value']");
    private By Vwinrate=By.xpath("//div[text()='Win Rate']");
    private By Vavgsales=By.xpath("//div[text()='Avg Sales Cycle']");
    private By Vyearlyrevn=By.xpath("//h2[contains(text(),'Yearly Revenue')]");
    private By Vpipevalue=By.xpath("//h2[contains(text(),'Pipeline')]");
    private By Vkanbanbtn=By.xpath("//span[text()='Kanban']");
    private By Vkanrediectpage=By.xpath("//h1[contains(text(),'Sales')]");
    private By viewall=By.xpath("//span[text()='View All ']");
    private By Vviewvalid=By.xpath("//h1[contains(text(),'Contacts ')]");
    private By taskbtn=By.xpath("//span[contains(text(),'Tasks ')]");
    private By Vtashpage=By.xpath("//h1[text()='Follow-Up']");
    private By Vdash=By.xpath("//span[text()='Dashboard']");
    private By Vlogout=By.xpath("//span[text()='Logout']");
    
    
  
	public Loginpage( WebDriver driver) {
			this.utils= new Elementutils(driver);
	}
	public boolean isLoginpageDisplayed() {
		return utils.isDisplayed(Vloginpage);
	}

	public void EnterUsername(String string) {
		utils.sendKeys(Email, string);
	}
	public void EnterPassword(String string) {
		utils.sendKeys(Password, string);
	}
	public void ClickLogin() {
		utils.click(Logbtn);
	}

	public void validation(String expected) {
		switch (expected) {
		case "invalid":
			String actual = utils.getText(charlongerr);
			Assert.assertEquals("Password must be at least 6 characters long", actual);
			System.out.println(actual);
			break;

		case "valierror":
			String actual1 = utils.getText(validationfailederr);
			Assert.assertEquals("Validation failed", actual1);
			System.out.println(actual1);
			break;
			
		case "emptyemail":
			String actual2 = utils.getText(emptyemailerr);
			Assert.assertEquals("Email cannot be empty", actual2);
			System.out.println(actual2);
			break;
			
		case "emptypass":
			String actual3 = utils.getText(emptypaslerr);
			Assert.assertEquals("Password cannot be empty", actual3);
			System.out.println(actual3);
			break;	
		
		case "emptypassword":
			String actual4 = utils.getText(emptypaslerr);
			Assert.assertEquals("Password cannot be empty", actual4);
			System.out.println(actual4);
			break;
			
		case "emptyemaill":
			String actual5 = utils.getText(emptypaslerr);
			Assert.assertEquals("Email cannot be empty", actual5);
			System.out.println(actual5);
			break;	
			
		case "invalidpass":
			String actual6 = utils.getText(invalidpass);
			Assert.assertEquals("Password must be at least 6 characters long", actual6);
			System.out.println(actual6);
			break;	
		case "valid":
			String actual7 = utils.getText(Vlogout);
			Assert.assertEquals("Logout", actual7);
			System.out.println(actual7);
			break;	
		case "default":
			System.out.println("result not matching");
			
			
			
		}
		

	}
	public void validlogin() {
		utils.sendKeys(Email, "tony.kiaqtechnologies@gmail.com");
		utils.sendKeys(Password, "Tony@1234");
		utils.click(Logbtn);
	}
	}

