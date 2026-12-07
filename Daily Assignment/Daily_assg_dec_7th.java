package Selenium;

import org.openqa.selenium.chrome.*;

import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Daily_assg_dec_7th {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://files.wiseapp.live/upload_files/6932afb3c05630afe5a997f1/upload_845984b1-ad93-430a-846d-78099578ebbe.html");
		Thread.sleep(5000);

		driver.findElement(By.id("simpleAlert")).click();
		Alert simplealert = driver.switchTo().alert();
		Thread.sleep(2000);
	
		System.out.println(simplealert.getText());
		Thread.sleep(2000);
		simplealert.accept();

		driver.findElement(By.name("confirmAlert")).click();
		Alert confirmAlert = driver.switchTo().alert();
		Thread.sleep(2000);
		System.out.println(confirmAlert.getText());
		Thread.sleep(2000);
		confirmAlert.dismiss();

		List<WebElement> PromptAlert = driver.findElements(By.tagName("button"));
		PromptAlert.get(2).click();
		Alert prompttab = driver.switchTo().alert();
		prompttab.sendKeys("Shakti vel S");
		Thread.sleep(2000);
		prompttab.accept();

		WebElement result = driver.findElement(By.id("result"));
		System.out.println(result.getText());
}

}
