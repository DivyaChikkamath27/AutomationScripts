package com.ecommerce.flipkart.copy;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.chrome.ChromeDriver;

public class ResizeRelocateTheBrowser {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		Thread.sleep(1000);
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
        Thread.sleep(1000);
		driver.manage().window().setSize(new Dimension(400,600));
		Thread.sleep(1000);
		driver.manage().window().setPosition(new Point(200,300));
		Thread.sleep(2000);
		driver.manage().window().minimize();
		Thread.sleep(2000);			
		driver.manage().window().maximize();

		

	}

}
