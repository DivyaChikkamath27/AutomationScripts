package com.ecommerce.flipkart.copy;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsByClassNameEx2 {

	public static void main(String[] args) {
		String expectedUrl="https://www.myntra.com/casual-shirt-for-men\r\n";
				
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.myntra.com/");
		WebElement casualShirt=driver.findElement(By.className("desktop-searchBar"));
		casualShirt.sendKeys("Casual shirt for men");
		WebElement searchButton=driver.findElement(By.className("desktop-submit"));
		searchButton.click();
		String actualUrl=driver.getCurrentUrl();
		System.out.println(actualUrl);
		if(expectedUrl.contains(actualUrl)) {
			System.out.println("Product list page is valid");
			
		}
		else {
			System.out.println("Product list page is not valid");
		}
		
		
		
		
		
	

	}

}
