package extra;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import object_repository.FbLoginPage;

public class Facebook {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.facebook.com/");
		
		FbLoginPage fbLogP=new FbLoginPage(driver);
		WebElement un=fbLogP.getUn();
		WebElement pwd=fbLogP.getPwd();
		WebElement login=fbLogP.getLogBtn();
		driver.navigate().refresh();
		
		
		un.sendKeys("admin");
		pwd.sendKeys("3219");
		login.click();
		
		Thread.sleep(2000);
		//driver.quit();
	}
}
