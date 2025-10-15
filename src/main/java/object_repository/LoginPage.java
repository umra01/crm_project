package object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
		
	}
	//@FindBy(name="user_name")
	@FindAll({ @FindBy(name = "user_name"), @FindBy(id = "username"), @FindBy(css = "input[title='un']") })
	private WebElement un;

	
	
	@FindBy(name="user_password")
	private WebElement pwd;
	
	@FindBy(id="submitButton")
	private WebElement logBtn;

	public WebElement getUn() {
		return un;
	}

	public WebElement getPwd() {
		return pwd;
	}

	public WebElement getLogBtn() {
		return logBtn;
	}
	public void loginTOCRM(String username,String password ) {
		getUn().sendKeys("admin");
		getPwd().sendKeys("manager");
		getLogBtn().click();
	}
}
