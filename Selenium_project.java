package Assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium_project {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub

		ChromeDriver driver = new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.airbnb.co.in/");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//button[text()='Got it']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[text()='Where']")).click();
		Thread.sleep(2000);

		driver.findElement(By.xpath("//input[@type='search']")).sendKeys("Lonavala, Maharashtra");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[text()='Lonavala, Maharashtra']")).click();
		Thread.sleep(5000);
		
		WebElement fromdate= driver.findElement(By.xpath("//button[@aria-label='8, Friday, January 2027. Available. Select as check-in date.']"));
		fromdate.click();
		Thread.sleep(4000);
		WebElement todate= driver.findElement(By.xpath("//button[@aria-label='9, Saturday, January 2027. Available. Select as checkout date.']"));
		todate.click();
		Thread.sleep(2000);
		
		
		driver.findElement(By.xpath("//*[text()='Add guests']")).click();
		Thread.sleep(2000);
		WebElement adultsclick = driver.findElement(By.xpath("(//span[@class='i119wk9j atm_e2_qslrf5 atm_vy_qslrf5 atm_l8_14y27yu dir dir-ltr'])[2]"));
		
		for(int i=1; i<=2; i++)
		{
			adultsclick.click();
			Thread.sleep(2000);
		}
		
		driver.findElement(By.xpath("//*[text()='Search']")).click();
		
		
		List<WebElement> hotelprizelist= driver.findElements(By.xpath("class=\"uesosmo atm_7l_8m3bwy atm_cs_uvf8uy atm_rd_14k51in atm_rq_glywfm atm_cs_25xu20__1v156lz dir dir-ltr\""));
		
		
		
		
	}

}
