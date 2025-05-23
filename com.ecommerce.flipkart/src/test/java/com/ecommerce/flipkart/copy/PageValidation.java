package com.ecommerce.flipkart.copy;

import org.openqa.selenium.chrome.ChromeDriver;

public class PageValidation {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmli ve.com/");
		Thread.sleep(1000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		String expectedTitle="OrangeHRM";
		String actualUrl=driver.getCurrentUrl();
		String actualTitle=driver.getTitle();
		String sourceCode=driver.getPageSource();
		System.out.println(actualUrl);
		System.out.println(actualTitle);
		System.out.println(sourceCode);
		if(actualTitle.contains(expectedTitle)) {
			System.out.println("Orange HRM Page is Displayed");
		}
		else {
			System.out.println("Orange HRM Page is not Displayed");

		}
		
	

	}

}
