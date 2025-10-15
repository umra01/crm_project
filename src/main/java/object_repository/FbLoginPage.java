package object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FbLoginPage {
	public  FbLoginPage(WebDriver driver) {
		PageFactory.initElements( driver,this);
	}
	@FindBy(id="email")
	private WebElement un;
	
	@FindBy(id="pass")
	private WebElement pwd;
	
	@FindBy(name="login")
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
}
