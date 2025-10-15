package organization;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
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
import org.testng.annotations.Test;

import generic_utility.FileUtility;
import generic_utility.WebDriverUtility;
import object_repository.HomePage;
import object_repository.LoginPage;
import object_repository.OrgPage;

public class CreateOrgTest {
	//public static void main(String[] args) throws InterruptedException, IOException {
	@Test	
	public void createOrgTest() throws InterruptedException, IOException {
		
FileInputStream fis=new FileInputStream("C:\\Users\\umras\\OneDrive\\Documents\\java eclipse program\\vtiger-crm-framework-A11\\src\\main\\resources\\commondata.properties");
		
		Properties pObj=new Properties();
		pObj.load(fis);
		
		String BROWSER= pObj.getProperty("bro");
		String URL= pObj.getProperty("url");
		String USERNAME= pObj.getProperty("un");
		String PASSWORD= pObj.getProperty("pwd");
		
	/*	FileInputStream fis1=new FileInputStream("C:\\Users\\umras\\OneDrive\\Documents\\java eclipse program\\vtiger-crm-framework-A11\\src\\main\\resources\\testScrptData.xlsx");
			Workbook wb=WorkbookFactory.create(fis1);
			Sheet sh=wb.getSheet("Org");
			String orgName=sh.getRow(4).getCell(0).getStringCellValue()+((int)Math.random()*9999);
			System.out.println(orgName);
		//	wb.close();*/
		FileUtility fUtil=new FileUtility();
		String orgName=fUtil.getStringDataFromExcelFile("Org", 1, 0)+ (int) (Math.random() * 9999);
			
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
		
		//driver.manage().window().maximize();
		WebDriverUtility wUtil=new WebDriverUtility(driver);
		wUtil.maxWindow();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		

		driver.get(URL);
		LoginPage lp=new LoginPage(driver);
		lp.loginTOCRM(USERNAME, PASSWORD);
	/*	WebElement un = driver.findElement(By.name("user_name"));
		WebElement pwd = driver.findElement(By.name("user_password"));
		LoginPage lp=new LoginPage(driver);
		WebElement un=lp.getUn();
		WebElement pwd=lp.getPwd();
		WebElement loginBtn=lp.getLogBtn();*/
		
		driver.navigate().refresh();
	//	un.sendKeys(USERNAME);
	//	pwd.sendKeys(PASSWORD);

		driver.findElement(By.id("submitButton")).click();
		
	//	driver.findElement(By.partialLinkText("Org")).click();
		HomePage hp=new HomePage(driver);
		hp.getOrgLink().click();
		
		/*driver.findElement(By.cssSelector("img[alt=\'Create Organization...\']")).click();
		WebElement orgField=driver.findElement(By.name("accountname"));
		 orgName="qspiders_"+ (int)(Math.random()*9999);
		orgField.sendKeys(orgName);
		driver.findElement(By.xpath("//input[@accesskey=\'S\']")).click();*/
		OrgPage op=new OrgPage(driver);
		op.getPlusIcon().click();
		WebElement orgField=op.getOrgNameField();
		orgField.sendKeys(orgName);
		op.getSaveBtn().click();
		
		String actOrgName= driver.findElement(By.id("dtlview_Organization Name")).getText();
		if(actOrgName.equals(orgName)) {
			System.out.println("Organization created Successfully");
		}else {
			System.out.println("Organization not created Successfully");
		}
		
		WebElement profile=driver.findElement(By.cssSelector("img[src='themes/softed/images/user.PNG']"));
		//Actions act=new Actions(driver);
		//act.moveToElement(profile).build().perform();
	//	WebDriverUtility wUtil=new WebDriverUtility(driver);
		
		wUtil.hover(profile);
		driver.findElement(By.linkText("Sign Out")).click();
				 
			Thread.sleep(5000);
		driver.quit();
	}

}
