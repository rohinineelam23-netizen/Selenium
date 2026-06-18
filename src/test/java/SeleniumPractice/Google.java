package SeleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Google {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com");
		driver.manage().window().maximize();
		WebElement e=driver.findElement(By.id("APjFqb"));
		e.sendKeys("Selenium WebDriver");
		Thread.sleep(3000);
		driver.quit();
	}

}
