package orange_hrm_stepdefinition;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HRM_StepDefinition {
	WebDriver driver;
	String actual;
	String expected;
	@Given("user launches URL {string} Orange HRM application")
	public void user_launches_url_orange_hrm_application(String url) {
	    driver=new ChromeDriver();
	    driver.manage().deleteAllCookies();
	    driver.manage().window().maximize();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    driver.navigate().to(url);
	}
	@When("user enters username as {string} and password as {string}")
	public void user_enters_username_as_and_password_as(String user, String pass) {
		driver.findElement(By.cssSelector("#txtUsername")).sendKeys(user);
		driver.findElement(By.cssSelector("#txtPassword")).sendKeys(pass);
	}
	@Then("user clicks Login button")
	public void user_clicks_login_button() {
		driver.findElement(By.xpath("//input[@class='button']")).click();    
	}
	@Then("user clicks on PIM menu")
	public void user_clicks_on_pim_menu() {
		driver.findElement(By.xpath("//*[@id=\"menu_pim_viewPimModule\"]/b")).click();	    
	}
	@Then("user clicks on Add Employee")
	public void user_clicks_on_add_employee() {
		driver.findElement(By.linkText("Add Employee")).click();   
	}
	@Then("user enters {string} {string} {string}")
	public void user_enters(String fname, String mname, String lname) {
		List<WebElement> fields = driver.findElements(By.cssSelector(".formInputText"));
		fields.get(0).sendKeys(fname);
		fields.get(1).sendKeys(mname);
		fields.get(2).sendKeys(lname);   
	}
	@Then("user captures the Employee ID")
	public void user_captures_the_employee_id() {
		actual = driver.findElement(By.cssSelector("input[name='employeeId']")).getAttribute("value");   
		Reporter.log(actual,true);
	}
	@Then("user clicks on Save button")
	public void user_clicks_on_save_button() {
		driver.findElement(By.cssSelector("#btnSave")).click();    
	}
	@Then("user validates the Employee ID")
	public void user_validates_the_employee_id() {
		expected = driver.findElement(By.cssSelector("input[name ='personal[txtEmployeeId]']")).getAttribute("value");	 
		Reporter.log(expected,true);
	}
	@Then("user closes the browser")
	public void user_closes_the_browser() {
		if(actual.equals(expected))
		{
			Reporter.log("Success");
		}
		else
		{
			Reporter.log("Unsuccess");
		}
		driver.quit();
	
	}
}
