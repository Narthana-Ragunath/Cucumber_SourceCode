package org.baseclass;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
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
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class BaseClass {

	public static WebDriver driver;
	public static Actions a;
	public static TakesScreenshot ts;
	public static JavascriptExecutor js;
	public static Select s;
	
	
public static void chromeBrowserConfiguration () {
	
	 driver = new ChromeDriver();
	
}
public static void firefoxBrowserConfiguration() {
	
	 driver = new FirefoxDriver();
	
}
public static void internetExplorerConfiguration() {
	
	driver = new InternetExplorerDriver();
	
}
public static void edgeConfiguration() {
	
	driver = new EdgeDriver();
}
public static void launchUrl(String url) {
	
	driver.get(url);
	
}
public static void maximizeWindow() {
	
	driver.manage().window().maximize();
	
}
public static void minimizeWindow() {
	
	driver.manage().window().minimize();
	
}
public static void getTitle() {
	
	String title = driver.getTitle();
	System.out.println(title);
	
}
public static void getcurrentUrl() {
	
	String currentUrl = driver.getCurrentUrl();
	System.out.println(currentUrl);
	
}
public static void closeBrowser() {
	
	driver.close();
	
}
public static void quitBrowser() {
	
	driver.quit();
	
}
public static void TextBox(WebElement element , String values) {
	
	element.sendKeys(values);
	
}
public static void clickButton(WebElement element) {
	
	element.click();
	
}
public static void getText(WebElement element) {
	
	String text = element.getText();
	System.out.println(text);
	
}
public static void getAttributeName(WebElement element, String name) {
	
	String attribute = element.getAttribute(name);
	System.out.println(attribute);
}
public static void getAttributevalue(WebElement element, String values) {
	
	String attribute = element.getAttribute(values);
	System.out.println(attribute);
	
}
public static void conditionalWait(long time) throws InterruptedException {
	
	Thread.sleep(time);
	
}
public static void implicitWait(long times) {
	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(times));
	
}

public static void mouseActions(WebElement element) {
	
	a = new Actions(driver);
	a.moveToElement(element).perform();
	
}
public static void dragAndDrop(WebElement source,WebElement destination) {
	
	a = new Actions(driver);
	a.dragAndDrop(source, destination).perform();
	
}
public static void doubleClick() {
	
	a = new Actions(driver);
	a.doubleClick().perform();
}
public static void contextClick() {
	
	a = new Actions(driver);
	a.contextClick().perform();
	
}
public static void takeScreenshot(String Location) throws IOException {
	
	ts = (TakesScreenshot) driver;
	File source = ts.getScreenshotAs(OutputType.FILE);
	File destination = new File(Location);
	FileUtils.copyFile(source, destination);
	
}
public static void javaScriptExecutor(String command, WebElement element) {
	
	js = (JavascriptExecutor)driver;
	js.executeScript(command, element);
	
}
public static void jsClick(WebElement element) {
	
	js = (JavascriptExecutor)driver;
	js.executeScript("arguments[0].click()", element);
	
}
public static void jsGetAttribute(String command, WebElement element) {
	
	js = (JavascriptExecutor)driver;
	js.executeScript(command, element);
//	js.executeScript("return arguments[0].getAttribute('value')", element);
	
}
public static void jsScrollIntoView(String command,WebElement element) {
	
	js = (JavascriptExecutor)driver;
	js.executeScript(command, element);
//	js.executeScript("arguments[0].scrollIntoView(true/false)", element);
	
}


public static void frames(WebElement element) {
	
	driver.switchTo().frame(element);
	
}
public static void framesId(String id) {
	
	driver.switchTo().frame(id);
	
}
public static void framesName(String name) {
	
	driver.switchTo().frame(name);
	
}
public static void framesIndex(int index) {
	
	driver.switchTo().frame(index);
	
}
public static void windowsHandling(String url) {
	
	driver.switchTo().window(url);
}
public static void windowsHandling1(String title) {
	
	driver.switchTo().window(title);
}
public static void windowsHandling2(String windowId) {
	
	driver.switchTo().window(windowId);
}
public static void windowsHandling() {
	
	String parentId = driver.getWindowHandle();
	Set<String> allId = driver.getWindowHandles();
	
	for(String eachId : allId) {
		if(!parentId.equals(eachId));
		driver.switchTo().window(eachId);
	}
}
public static void dropDownText(WebElement element, String text) {
	
	s = new Select (element);
	s.selectByVisibleText(text);
	
}
public static void dropDownIndex(WebElement element, int index) {
	
	s = new Select (element);
	s.selectByIndex(0);

}
public static void dropDownValue(WebElement element, String value) {
	
	s = new Select (element);
	s.selectByValue(value);

}
public static void dropDownMultiple(WebElement element) {
	
	s = new Select (element);
	s.isMultiple();
}
	
public static void dropDownAllOptions(WebElement element, String value) {  //foreach loop
	
	List <WebElement> options = s.getOptions();
	for (WebElement list : options) {
		String text = list.getText();
		System.out.println(text);
	}
}

public static void dropDownAllSelectedOption(WebElement element, String value) {  //foreach loop
	
	List <WebElement> allSelectedOptions = s.getOptions();
	for (WebElement list : allSelectedOptions) {
		String text = list.getText();
		System.out.println(text);
	}
}
	
public static void dropDownFirstOption(WebElement element, String value) {
		
		s.getFirstSelectedOption();
}

public static void dropDownDeselectByIndex(WebElement element, int index) {
	
	s.deselectByIndex(index);
}

public static void dropDownDeselectByText(WebElement element, String value) {
	
	s.deselectByVisibleText(value);
	
}

public static void dropDownDeselectByValue(WebElement element, String value) {
	
	s.deselectByValue(value);
}

public static void dropDownDeselectAll(WebElement element, String value) {
	
	s.getOptions();
	
}
public static String excelRead(String location, String sheet, int row, int cell) throws IOException {
	
	File f = new File (location);
	
	FileInputStream fis = new FileInputStream(f);
	
	Workbook w = new XSSFWorkbook(fis);
	
	Sheet s = w.getSheet(sheet);
	
	Row r = s.getRow(row);
	
	Cell c = r.getCell(cell);
	
	
	String value = "";
	
	int cellType = c.getCellType();
	
	if(cellType == 1) {
		
		value = c.getStringCellValue();
		System.out.println(value);
	}
	else if (DateUtil.isCellDateFormatted(c)) {
		
		Date dd = c.getDateCellValue();
		
		SimpleDateFormat sdf = new SimpleDateFormat("dd-mm-yyyy");
		
		value = sdf.format(dd);
		
		System.out.println(value);
		
	}
	
	else {
		double numericCellValue = c.getNumericCellValue();
		
		long l = (long) numericCellValue;
		
		value = String.valueOf(l);
		
	}
	return value;

}

public static void dateAndTimes() {
	Date d = new Date();
	System.out.println(d);
}
}
