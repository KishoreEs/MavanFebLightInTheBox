package org.reuse;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BaseClass {
	public static WebDriver driver;

	//WebDriver methods
	public static void openChrome() {
		 driver = new ChromeDriver();
		driver.manage().window().maximize();
	}
	public static void launchUrl(String url) {
	driver.get(url);
	}
	public static void getCurrentUrl() {
		String currentUrl = driver.getCurrentUrl();
	}
	public static void getTitle() {
		String title = driver.getTitle();
	}
	public static void close() {
		driver.close();
	}
	public static void quit() {
		driver.quit();
	}
	
	
	
	//WebElement methods
	public static void sendkeys(WebElement ele,String data) {
	ele.sendKeys(data);
	}
	public static void click(WebElement ele) {
	ele.click();
	}
	public static void getText(WebElement ele) {	
	String text=ele.getText();
	}
	public static void getAttribute(WebElement ele) {
	String text=ele.getAttribute("value");
	}
	
	
	//Alert
	public static void alertAccept() {
		Alert al = driver.switchTo().alert();
		al.accept();
		}
	public static void alertDismiss() {
		Alert al = driver.switchTo().alert();
		al.dismiss();
		}
	public static void alertGetText() {
		Alert al = driver.switchTo().alert();
		String text = al.getText();
		}
	public static void alertSendkeys(String data) {
		Alert al = driver.switchTo().alert();
		al.sendKeys(data);
	}
	
	
	//Actions
	public static void mouseHover(WebElement ele) {
	Actions a=new Actions(driver);
	a.moveToElement(ele).perform();
	}
	public static void dragAndDrop(WebElement sourceEle,WebElement targetEle) 
	{
	Actions a=new Actions(driver);
	a.dragAndDrop(sourceEle, targetEle).perform();
	}
	public static void doubleClick(WebElement ele) {
	Actions a=new Actions(driver);
	a.doubleClick(ele).perform();
	}
	public static void rightClick(WebElement ele) {
	Actions a=new Actions(driver);
	a.contextClick(ele).perform();
	}
	public static void shiftPress() {
	Actions a=new Actions(driver);
	a.keyDown(Keys.SHIFT).perform();
	}
	public static void shiftRelease() {
	Actions a=new Actions(driver);
	a.keyUp(Keys.SHIFT).perform();
	}
	
	//TakesScreenShot
	public static void screenShot(String name) throws IOException {
		TakesScreenshot screenShot = (TakesScreenshot)driver;
		File temp = screenShot.getScreenshotAs(OutputType.FILE);
		File project = new File("S:\\Esk_Workspace\\MavenJan\\ScreenShot\\"+name+".png");
		FileUtils.copyFile(temp, project);
	}
	
	
	//Frame
	public static void frameIndex(int index) {
		WebDriver frame = driver.switchTo().frame(index);
	}
	public static void frameLocator(String locator) {
		WebDriver frame = driver.switchTo().frame(locator);
	}
	public static void frameWebEle(WebElement ele) {
		WebDriver frame = driver.switchTo().frame(ele);
	}
	public static void outerFrame() {
		driver.switchTo().parentFrame();
	}
	public static void mainFrame() {
		driver.switchTo().defaultContent();
	}
	
	
	//Javascript Executor
	public static void jsclick(WebElement ele) {
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].click()", ele);
	}
	public static void jsSendkeys(WebElement ele,String sendkey) {
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].setAttribute('value','"+sendkey+"')",ele);
	}
	public static void jsGetAttribute(WebElement ele) {
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].getAttribute('value')", ele);
	}
	public static void jsScroll(WebElement ele,boolean tf) {
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView("+tf+")", ele);
	}
	
	//Windows Handling
	public static void windowUrl(String url) {
	driver.switchTo().window(url);
	}
	public static void windowTitle(String title) {
	driver.switchTo().window(title);
	}
	public static void windowId(String windowid) {
	driver.switchTo().window(windowid);
	}
	public static void parentId() {
		String parentId = driver.getWindowHandle();
	}
	public static void allWindowId(int index) {
	Set<String> allWindow = driver.getWindowHandles();
	List<String> li = new ArrayList();
	li.addAll(allWindow);
	driver.switchTo().window(li.get(index));
	}
	
	
	//DropDown
	public static void selectByIndex(WebElement dropdownEle,int index) {
	Select s=new Select(dropdownEle);
	s.selectByIndex(index);
	}
	public static void selectByVisibletext(WebElement dropdownEle,String 
	blacktext) {
	Select s=new Select(dropdownEle);
	s.selectByValue(blacktext);
	}
	public static void selectByValue(WebElement dropdownEle,String value) {
	Select s=new Select(dropdownEle);
	s.selectByValue(value);
	}
	public static void isMultiple(WebElement dropdownEle) {
	Select s=new Select(dropdownEle);
	boolean multiple = s.isMultiple();
	System.out.println(multiple);
	}
	public static void getOptions(WebElement dropdownEle) {
	Select s=new Select(dropdownEle);
	List<WebElement> options = s.getOptions();
	for(WebElement eachEle : options) {
		String value = eachEle.getText();
		System.out.println(value);
	}
	}
	public static void getAllSelectedOption(WebElement dropdownEle) {
	Select s=new Select(dropdownEle);
	List<WebElement> allSelectedOptions = s.getAllSelectedOptions();
	for(WebElement selectedEle : allSelectedOptions) {
		String value = selectedEle.getText();
		System.out.println(value);
	}
	}
	public static void getFirstSelectedOption(WebElement dropdownEle) {
	Select s=new Select(dropdownEle);
	WebElement firstSelectedOption = s.getFirstSelectedOption();
	String value = firstSelectedOption.getText();
	System.out.println(value);
	}
	public static void deselectAll(WebElement dropdownEle) {
	Select s=new Select(dropdownEle);
	s.deselectAll();
	}
	public static void deselectByIndex(WebElement dropdownEle,int index) {
	Select s=new Select(dropdownEle);
	s.deselectByIndex(index);
	}
	public static void deselectByVisibletext(WebElement dropdownEle,String 
	blacktext) {
	Select s=new Select(dropdownEle);
	s.deselectByValue(blacktext);
	}
	public static void deselectByValue(WebElement dropdownEle,String value) {
	Select s=new Select(dropdownEle);
	s.deselectByValue(value);
	}
	
	//wait
	//ImplicitWait
	public static void implicitWait(int seconds) {
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
	}
	
	//WebDriver Wait
	public static void webDriverWait(int seconds,String webDriverWaitMethod) {
	WebDriverWait w=new WebDriverWait(driver,Duration.ofSeconds(seconds));
	//w.until(ExpectedCondition,webDriverWaitMethod);
	}
	
	//FluentWait
	public static void fluentWait(int seconds,int millisec) {
	FluentWait<WebDriver> f=new FluentWait<WebDriver>
	(driver).withTimeout(Duration.ofSeconds(seconds))
	.pollingEvery(Duration.ofMillis(millisec))
	.ignoring(Throwable.class);
	//f.until(ExpectedCondition,webDriverWaitMethod);
	}

	
	//Robot
	public static void copy() throws AWTException {
		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_C);
		r.keyRelease(KeyEvent.VK_C);
		r.keyRelease(KeyEvent.VK_CONTROL);
	}
	public static void cut() throws AWTException {
		
		Robot r=new Robot();
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_X);
		r.keyRelease(KeyEvent.VK_X);
		r.keyRelease(KeyEvent.VK_CONTROL);
	}
	public static void paste() throws AWTException {
	Robot r = new Robot();
	r.keyPress(KeyEvent.VK_CONTROL);
	r.keyPress(KeyEvent.VK_V);
	r.keyRelease(KeyEvent.VK_V);
	r.keyRelease(KeyEvent.VK_CONTROL);
	}
 
	public static void enter() throws AWTException {
	Robot r = new Robot();
	r.keyPress(KeyEvent.VK_ENTER);
	r.keyRelease(KeyEvent.VK_ENTER);
	
	}
	public static void down() throws AWTException {
	 Robot r = new Robot();
		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);

	}

	 public static void tab() throws AWTException {
	Robot r = new Robot();
	r.keyPress(KeyEvent.VK_TAB);
	r.keyRelease(KeyEvent.VK_TAB);
}
	 
	 
	 //Excel file
	 public static String readFromExcel(String sht,int rw,int cl) throws IOException {
			File f = new File("S:\\Esk_Workspace\\MavenFeb\\XLFolder\\JanTestData.xlsx");
			FileInputStream fis = new FileInputStream(f);			
			Workbook w = new XSSFWorkbook(fis);			
			Sheet sh= w.getSheet(sht);			
			Row r = sh.getRow(rw);			
			Cell c= r.getCell(cl);
			
			int type = c.getCellType();
			String value ="";
			if(type==1) {
				value = c.getStringCellValue();
				
			}
			else if(DateUtil.isCellDateFormatted(c)) {
				Date dd = c.getDateCellValue();
				SimpleDateFormat sdf = new SimpleDateFormat("dd-mm-yyyy");
				 value = sdf.format(dd);
			}
			else {
				double num = c.getNumericCellValue();
				long l = (long)num;
				 value = String.valueOf(l);
			}
			return value;
	}
	

}
