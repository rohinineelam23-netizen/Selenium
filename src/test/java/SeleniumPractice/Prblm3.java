package SeleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Prblm3 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com");
		Thread.sleep(3000);
		WebElement e1=driver.findElement(By.name("q"));
		e1.sendKeys("selenium automation");
		e1.sendKeys(Keys.ENTER);
		String name=driver.getTitle();
		System.out.println(name);
		driver.close();
		
	}

}
