package SeleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Prblm1 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com");
		WebElement e1=driver.findElement(By.tagName("textarea"));
		e1.sendKeys("selenium automation");
		e1.sendKeys(Keys.ENTER);
		Thread.sleep(2000);
		driver.close();
	}

}
