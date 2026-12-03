package Selenium;

import org.openqa.selenium.chrome.*;
import org.openqa.selenium.support.ui.Select;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Daily_assg_dec_3rd {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub

		WebDriver d = new ChromeDriver();
		d.get("https://files.wiseapp.live/upload_files/6932afb3c05630afe5a997f1/upload_bf5a5ffc-199b-4418-bd12-3831fe417c43.html");
		Thread.sleep(2000);
		d.manage().window().maximize();
		WebElement iFrame= d.findElement(By.id("colorFrame"));
		d.switchTo().frame(iFrame);
		Thread.sleep(2000);
		WebElement dropdown = d.findElement(By.id("colorDropdown"));
		Select dp = new Select(dropdown);
		dp.selectByContainsVisibleText("Green");
		Thread.sleep(2000);
	
	}

}
