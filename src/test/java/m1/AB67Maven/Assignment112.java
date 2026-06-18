package m1.AB67Maven;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment112 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com");
		Thread.sleep(3000);
		WebElement e1=driver.findElement(By.className("gLFyf"));
		e1.sendKeys("$tsla");
		Thread.sleep(3000);
		driver.quit();
		
	}

}
