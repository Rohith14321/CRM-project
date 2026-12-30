package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import junit.framework.Assert;
import utilities.Elementutils;

public class Dashboard{ 
	private WebDriver driver;

	public Dashboard(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver, this);

	}
	
	private Elementutils utils;
	private By Vdashp=By.xpath("//span[text()='Logout']");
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
    
    public void dashboardvalidation()  {
    	
    	utils.isDisplayed(Vdashp);
    	
    }
    
    public void closeownvalidattion() {
    	Assert.assertTrue(utils.isDisplayed(Vcloswon));

	}
    
    public void activepipelinevali() {
    	Assert.assertTrue(utils.isDisplayed(Vactpip));
    	

	}
    
    public void winratevali() {
    	Assert.assertTrue(utils.isDisplayed(Vwinrate));

	}
    
    public void avgsalesratevali() {
    	Assert.assertTrue(utils.isDisplayed(Vavgsales));
    	

	}
    
    public void trendvstargetvali() {
    	Assert.assertTrue(utils.getText(Vyearlyrevn).contains("Yearly"));

	}
    
    public void pipelinevaluevali() {
    	Assert.assertTrue(utils.getText(Vpipevalue).contains("Pipeline"));

	}
    
    public void kanbanclick() {
		utils.click(Vkanbanbtn);

	}
    
    public void redirectedkanbanvali() {
    	Assert.assertTrue(utils.getText(Vkanrediectpage).contains("Sales"));

	}
    
    public void Topaivali() {
    	Assert.assertTrue(utils.isDisplayed(Vtopai));

	}
    
    public void viewallclick() {
		utils.click(viewall);

	}
    
    public void viewallredirectedvali() {
    	Assert.assertTrue(utils.getText(Vviewvalid).contains("Contacts "));

	}
    
    public void actionbletask() {
    	Assert.assertTrue(utils.isDisplayed(Vacttaskeleent));

	}
    
    
    public void taskbtnclick() {
    	utils.click(taskbtn);

	}
    
    
    public void redirectedtaskhubpg() {
    	Assert.assertTrue(utils.isDisplayed(Vtashpage));

	}
    	
		
	
}
