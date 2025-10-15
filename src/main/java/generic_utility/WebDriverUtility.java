package generic_utility;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {
	WebDriver driver;
	Actions act;
	WebDriverWait wait;
	
	public WebDriverUtility(WebDriver driver) {
		this.driver=new ChromeDriver();
		this.act=new Actions(driver);
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	
	}
	
	public void maxWindow() {
		driver.manage().window().maximize();
	}
	
	public void fullScreen() {
		driver.manage().window().fullscreen();
	}
	public void hover(WebElement element) {
		act.moveToElement(element).build().perform();
	}
	public void rightClick(WebElement element) {
		act.contextClick(element).perform();
	}
	public void clickAndHold(WebElement element) {
		act.clickAndHold(element).perform();
	}
	
	
	public void select(WebElement element,String value) {
		Select sel=new Select(element);
		sel.selectByValue(value);
	}
	public void select(WebElement element,int index) {
		Select sel=new Select(element);
		sel.selectByIndex(index);
	}
	public void select(String visibleText,WebElement element) {
		Select sel=new Select(element);
		sel.selectByVisibleText(visibleText);
	}
	
	public void waitForElementClickable(WebElement element) {
		wait.until(ExpectedConditions.elementToBeClickable(element));
	}
	public void waitAndClick(WebElement element) {
		waitForElementClickable(element);
		element.click();
	}
	public void clearAndSendKeys(WebElement element, String text) {
		element.clear();
		element.sendKeys(text);
	}
	
	public void takeScreenshot(String screenshotName) throws IOException{
		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		File dest = new File("./screenshots/" + screenshotName + ".png");
		FileHandler.copy(src, dest);
	}
	
	
	public void pressEnter(WebElement element) {
		element.sendKeys(Keys.ENTER);
	}
	public void pressEscape(WebElement element) {
		element.sendKeys(Keys.ESCAPE);
	}
	public void pressTab(WebElement element) {
		element.sendKeys(Keys.TAB);
	}
	public void pressCtrlC(WebElement element) {
		element.sendKeys(Keys.chord(Keys.CONTROL, "c"));
	}

	public void pressCtrlV(WebElement element) {
		element.sendKeys(Keys.chord(Keys.CONTROL, "v"));
	}

	
	public void closeAllChildWindows(String parentWindowHandle) throws InterruptedException{
		Set<String> windowHandles=driver.getWindowHandles();
		for(String handle : windowHandles) {
			if(!handle.equals(parentWindowHandle)) {
				driver.switchTo().window(handle);
				Thread.sleep(1000);
				driver.close();
				
			}
		}
	}

}
