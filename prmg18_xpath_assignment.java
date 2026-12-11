package Assignment;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import java.util.List;

import org.openqa.selenium.*;

public class prmg18_xpath_assignment {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.engineerdiaries.com/selenium");
		Thread.sleep(5000);

		// Print Employee ID, Name, Department, Report ID
		List<WebElement> headers = driver.findElements(By.xpath("//thead//th"));

		for (WebElement h : headers) {
			System.out.print(h.getText() + "\t");
		}
		System.out.println();
		Thread.sleep(2000);
		
		

		// Print Report IDs (501 to 510)
		List<WebElement> reports = driver.findElements(By.xpath("//tbody/tr/td[4]"));

		for (WebElement r : reports) {
			System.out.print(r.getText() + " , ");
		}
		System.out.println();
		Thread.sleep(2000);
	
		
		

		// Print complete employee details of EMP105
		WebElement emp = driver.findElement(By.xpath("//tr[td[normalize-space()='EMP105']]"));

		System.out.println(emp.getText());
		Thread.sleep(2000);
		System.out.println();
		

		// Print Employee IDs (EMP101 to EMP110)
		List<WebElement> empIDs = driver.findElements(By.xpath("//tbody/tr/td[1]"));

		for (WebElement e : empIDs) {
			System.out.print(e.getText() + " , ");
		}
		System.out.println();
		Thread.sleep(2000);
		
		

		// Print all Department names
		List<WebElement> departments = driver.findElements(By.xpath("//tbody/tr/td[3]"));

		for (WebElement d : departments) {
			System.out.print(d.getText() + " , ");
		}

	}

}
