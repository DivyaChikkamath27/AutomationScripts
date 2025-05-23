package com.ecommerce.flipkart.copy;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsByClassName {

	public static void main(String[] args) {
		String expectedTitle="Iphone 16- Buy Products Online at Best Price in India - All Categories | Flipkart.com";

		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		WebElement phone=driver.findElement(By.className("Pke_EE"));
		phone.sendKeys("iphone 16");
		WebElement searchButton=driver.findElement(By.className("_2iLD__"));
		searchButton.click();
		String actualTitle=driver.getTitle();
		System.out.println(actualTitle);
		if(actualTitle.contains(expectedTitle)) {
			System.out.println("Product list page is valid");
		}
		else {
			System.out.println("product list page is not valid");
		}
		
		
		

	}

}
