package testNGExtra;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class SauceDemoTest {
	
	@Test(dataProvider= "getData")
	public void loginToSauceDemo(String un,String pwd) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.saucedemo.com/v1/");
		WebElement username=driver.findElement(By.id("user-name"));
		WebElement password=driver.findElement(By.id("password"));
		username.sendKeys(un);
		password.sendKeys(pwd);
		System.out.println(username);
		System.out.println(password);
		driver.findElement(By.id("login-button")).click();
		
		Thread.sleep(5000);
		driver.quit();
	}
	@DataProvider
	public Object[][] getData(){
		Object[][] cred=new Object[4][2];
		
		cred[0][0]="standard_user";
		cred[0][1]="secret_sauce";
		
		cred[1][0]="locked_out_user";
		cred[1][1]="secret_sauce";
		
		cred[2][0]="problem_user";
		cred[2][1]="secret_sauce";
		
		cred[3][0]="performance_glitch_user";
		cred[3][1]="secret_sauce";
		return cred;
		
	}

}
