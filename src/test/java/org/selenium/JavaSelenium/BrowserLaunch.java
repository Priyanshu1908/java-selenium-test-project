package org.selenium.JavaSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class BrowserLaunch {
	
	static WebDriver driver;
	public static String browser;
	static WebElement searchBox;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		BrowserLaunch browser = new BrowserLaunch();
		browser.launchBrowser("chrome");
		browser.navigateToUrl("https://www.google.com");
		searchBox = driver.findElement(By.name("q"));
		browser.searchText("Selenium");
		//browser.closeBrowser();

	}
	
	public void launchBrowser(String browser) {
		
		switch (browser) {
		case "chrome":
			
			driver = new ChromeDriver();
			
			break;
		case "edge":
			
			driver = new EdgeDriver();
			
			break;

		default:
			break;
		}
	}
	
	public void navigateToUrl(String Url) {
		driver.manage().window().maximize();
		driver.get(Url);
	}
	
	public void searchText(String text) {
		searchBox.sendKeys(text);
		searchBox.sendKeys(Keys.ENTER);
	}
	
	public void closeBrowser() {
		driver.close();
	}

}
