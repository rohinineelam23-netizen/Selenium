package m1.AB67Maven;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment132 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://services2.passportindia.gov.in/forms/registration");
		Thread.sleep(8000);
		WebElement e1=driver.findElement(By.tagName("select"));
		e1.click();
		e1.sendKeys("Hyderabad");
		e1.sendKeys(Keys.ENTER);
		
	}

}
