package organization;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class CreateOrgTestWithIndustry {
	public static void main(String[] args) throws InterruptedException, IOException {
	//	WebDriver driver = new ChromeDriver();
		
FileInputStream fis=new FileInputStream("C:\\Users\\umras\\OneDrive\\Documents\\java eclipse program\\vtiger-crm-framework-A11\\src\\main\\resources\\commondata.properties");
		
		Properties pObj=new Properties();
		pObj.load(fis);
		
		String BROWSER= pObj.getProperty("bro");
		String URL= pObj.getProperty("url");
		String USERNAME= pObj.getProperty("un");
		String PASSWORD= pObj.getProperty("pwd");
		
		FileInputStream fis1=new FileInputStream("C:\\Users\\umras\\OneDrive\\Documents\\java eclipse program\\vtiger-crm-framework-A11\\src\\main\\resources\\testScrptData.xlsx");
		Workbook wb=WorkbookFactory.create(fis1);
		Sheet sh=wb.getSheet("Org");
		String orgName=sh.getRow(5).getCell(0).getStringCellValue()+((int)Math.random()*9999);
		System.out.println(orgName);	
		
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
	//	String orgName="qspiders_"+ (int)(Math.random()*9999);
		orgField.sendKeys(orgName);
		
		WebElement industry=driver.findElement(By.name("industry"));
		industry.click();
		Select sel=new Select(industry);
		sel.selectByValue("Biotechnology");
		String indName=sel.getFirstSelectedOption().getText();
		
		driver.findElement(By.xpath("//input[@value='  Save  ']")).click();
		
		String actIndustry=driver.findElement(By.id("dtlview_Industry")).getText();
		if(actIndustry.equals(indName)) {
			System.out.println("Industry selected");
		}else {
			System.out.println("Industry Not selected");
		}
		
		WebElement profile=driver.findElement(By.cssSelector("img[src='themes/softed/images/user.PNG']"));
		Actions act=new Actions(driver);
		act.moveToElement(profile).build().perform();
		driver.findElement(By.linkText("Sign Out")).click();
		
		Thread.sleep(5000);
		driver.quit();
	}

}
