package troubleTickets;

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
import org.openqa.selenium.support.ui.Select;

public class createTroubleTickets {
		public static void main(String[] args) throws IOException  {
		//	WebDriver driver = new ChromeDriver();
			
			FileInputStream fis=new FileInputStream("C:\\Users\\umras\\OneDrive\\Documents\\java eclipse program\\vtiger-crm-framework-A11\\src\\main\\resources\\commondata.properties");
			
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

			
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

			driver.get(URL);
			WebElement un = driver.findElement(By.name("user_name"));
			un.sendKeys(USERNAME);

			WebElement pwd = driver.findElement(By.name("user_password"));
			pwd.sendKeys(PASSWORD);
			driver.findElement(By.id("submitButton")).click();
			
			driver.findElement(By.linkText("Trouble Tickets")).click();
			driver.findElement(By.cssSelector("img[alt='Create Ticket...']")).click();
			
			WebElement title= driver.findElement(By.name("ticket_title"));
			title.sendKeys("TT1: Delayed response when logging in");
			
			WebElement AssignedTo=driver.findElement(By.cssSelector("input[type='radio']"));
			WebElement status=driver.findElement(By.name("ticketstatus"));
			Select sel=new Select(status);
			sel.selectByValue("Wait For Response");
			
		//	WebElement priority=driver.findElement(By.name("ticketseverities"));
		//		priority.click();
		//	Select sel1=new Select(priority);
		//		sel.selectByValue("Major");
				
			driver.findElement(By.cssSelector("img[src='themes/softed/images/select.gif']")).click();
			
			driver.findElement(By.linkText("Patricia Johnson")).click();
			
			
			
	//		driver.findElement(By.)
			

			
			
			
			
	}
}
