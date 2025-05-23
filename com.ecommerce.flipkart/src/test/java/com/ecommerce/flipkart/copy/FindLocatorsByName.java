package com.ecommerce.flipkart.copy;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindLocatorsByName {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(1000);
		driver.manage().window().maximize();
		WebElement email=driver.findElement(By.name("email"));
		email.sendKeys("divya2002@gmail.com");
		WebElement name=driver.findElement(By.name("name")); 
		name.sendKeys("Divya");
		WebElement password=driver.findElement(By.name("password")); 
		password.sendKeys("123456");
		
		
		
		

	}

}
