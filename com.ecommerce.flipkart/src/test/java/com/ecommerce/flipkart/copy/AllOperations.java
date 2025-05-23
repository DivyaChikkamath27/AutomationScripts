package com.ecommerce.flipkart.copy;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;

public class AllOperations {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.get("https://www.facebook.com/");
		Thread.sleep(2000);
		driver.manage().window().setSize(new Dimension(400,600));
		Thread.sleep(2000);
		driver.manage().window().setPosition(new Point(200,300));
		Thread.sleep(2000);
		driver.manage().window().minimize();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.navigate().to("https://www.flipkart.com/account/login?ret=/");
		Thread.sleep(2000);
		driver.navigate().back();
		Thread.sleep(2000);
		driver.navigate().forward();
		Thread.sleep(2000);
		driver.navigate().refresh();
		Thread.sleep(2000);
		String expectedTitle="Here's the amazing journey that you've had with Flipkart";
		String actualUrl=driver.getCurrentUrl();
		String actualTitle=driver.getTitle();
		String sourceCode=driver.getPageSource();
		System.out.println(actualUrl);
		System.out.println(actualTitle);
		System.out.println(sourceCode);
		if(actualTitle.contains(expectedTitle)) {
			System.out.println("Flipkart page is valid");
			
		}
		else {
			System.out.println("Flipkart page is not valid");
		}
		
		
		
	}

}
