package organization;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class createEmployees {
	public static void main(String[] args) throws InterruptedException, IOException {
		
		FileInputStream fis =new FileInputStream("C:\\Users\\umras\\OneDrive\\Documents\\java eclipse program\\vtiger-crm-framework-A11\\src\\main\\resources\\commondata.properties");
		
		Properties pObj=new Properties();
		pObj.load(fis);
		
		String BROWSER= pObj.getProperty("bro");
		String URL= pObj.getProperty("url");
		String USERNAME= pObj.getProperty("un");
		String PASSWORD= pObj.getProperty("pwd");
		
		WebDriver driver = null;
		if(BROWSER.equals("chrome")) {
			driver=new ChromeDriver();
		}else if(BROWSER.equals("edge")) {
			driver=new EdgeDriver();
		}else if(BROWSER.equals("firefox")) {
			driver=new FirefoxDriver();
		}else {
			driver=new ChromeDriver();
		}	
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		driver.get(URL);
		WebElement un = driver.findElement(By.name("user_name"));
		un.sendKeys(USERNAME);

		WebElement pwd = driver.findElement(By.name("user_password"));
		pwd.sendKeys(PASSWORD);

		driver.findElement(By.id("submitButton")).click();
		
		driver.findElement(By.partialLinkText("Org")).click();
		driver.findElement(By.cssSelector("img[alt=\'Create Organization...\']")).click();
		
		WebElement orgField=driver.findElement(By.name("accountname"));
		String orgName="qspiders_"+ (int)(Math.random()*9999);
		orgField.sendKeys(orgName);
				
		
		WebElement empField=driver.findElement(By.id("employees"));
		String emp="123"+(int)(Math.random()*9999);
		empField.sendKeys(emp);
		driver.findElement(By.xpath("//input[@value='  Save  ']")).click();
		
		String actEmp=driver.findElement(By.id("dtlview_Employees")).getText();
		if(actEmp.equals(emp)) {
			System.out.println("EmpName created");
		}else {
			System.out.println("EmpName not created");
		}
		WebElement profile=driver.findElement(By.cssSelector("img[src='themes/softed/images/user.PNG']"));
		Actions act=new Actions(driver);
		act.moveToElement(profile).build().perform();
		driver.findElement(By.linkText("Sign Out")).click();
		
		Thread.sleep(5000);
		driver.quit();
	}
}


