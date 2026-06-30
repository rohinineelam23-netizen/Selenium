package m1.AB67Maven;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment125 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in");
		Thread.sleep(3000);
		WebElement e1=driver.findElement(By.id("searchDropdownBox"));
		e1.sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(1000);
		e1.sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(1000);
		e1.sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(1000);
		e1.sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(1000);
		e1.sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(1000);
		e1.sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(1000);
		e1.sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(1000);
		e1.sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(1000);
		
	}

}
