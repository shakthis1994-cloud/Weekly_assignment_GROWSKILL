package Selenium;

import org.openqa.selenium.chrome.*;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Daily_assg_dec2nd {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub

		WebDriver d = new ChromeDriver();
		d.get("https://files.wiseapp.live/upload_files/6932afb3c05630afe5a997f1/upload_d3ff7925-9ebc-4df2-aeb7-4df8fd205090.html");
		Thread.sleep(2000);
		d.findElement(By.id("username")).sendKeys("gsit");
		Thread.sleep(2000);
		d.findElement(By.name("pass")).sendKeys("gsit@123");
		Thread.sleep(2000);
		
		List<WebElement> allcolor = d.findElements(By.name("color"));

		for (int i = 0; i < allcolor.size(); i++) {

			allcolor.get(i).click();

		}

		d.quit();
	}

}
