package Selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class OpenApplication {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "E:\\Downloads\\Selenium_tools\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.facebook.com/");
		//driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();		//maximizes window
		driver.getTitle();
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("//a[normalize-space()='Create new account']")).click();
		//driver.close();
			
		driver. findElement(By.xpath("//input[@value='1']")).click();//Female
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@value='2']")).click();//Male
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@value='-1']")).click();//Custom
		// 2nd way - list creation
		Thread.sleep(2000);
		
		List<WebElement> radios = driver. findElements(By.xpath("//input[@type='radio']"));
		System.out.println("Total radio buttons: " + radios.get(0).isSelected());
		System.out.println(radios.get(1).isEnabled());
		System.out.println(radios.get(2).isDisplayed());
		
//		Select select = new Select(driver.findElement(By.id("year")));
//		List<WebElement> month= select.getOptions();
//		System.out.println(month.size());
//		month.get(5).click();
//		Thread.sleep(3000);
//		System.out.println(month.get(5).getText());
//		Thread.sleep(3000);
		
		driver.findElement(By.name("firstname")).sendKeys("Kiran");
		Thread.sleep(2000);
		driver.findElement(By.name("lastname")).sendKeys("Potdar");
		Thread.sleep(2000);
	
		String str = driver.findElement(By.xpath("//label[normalize-space()='Female']")).getText();
		System.out.println("Text : "+str);
		
		WebElement web = driver.findElement(By.xpath("//input[@value='2']"));
		System.out.println(web.getAttribute("value"));
		driver.quit();
	}
}
