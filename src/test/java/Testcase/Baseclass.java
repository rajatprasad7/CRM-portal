package Testcase;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import Utilis.ReadConfiguration;

public class Baseclass {
	public static WebDriver driver;
	ReadConfiguration r=new ReadConfiguration();
	String browser=r.getBrowser();
	String url=r.getUrl();
	@BeforeTest
	public void browser() {
		switch(browser.toLowerCase()) {
		case "chrome":
			driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			break;
		case "edge":
			driver=new EdgeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			break;
		case "firefox":
			driver=new FirefoxDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			break;
		}
	}
	public void Screenshot() throws IOException {
		TakesScreenshot tc=( TakesScreenshot) driver;
		File f1=tc.getScreenshotAs(OutputType.FILE);
		File f2=new File(System.getProperty("user.dir") + "/Screenshot/pok.png");
		FileUtils.copyFile(f1, f2);
		
	}
	@AfterTest
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}

}
