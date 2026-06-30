package m1.AB67Maven;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment139 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://pharmeasy.in/");
		Thread.sleep(5000);
		driver.manage().window().maximize();
		WebElement e1=driver.findElement(By.xpath("//button[@aria-label='Search']"));
		e1.sendKeys("dolo 650");
		e1.click();
		Thread.sleep(2000);
		WebElement e2=driver.findElement(By.xpath("(//button[@type='submit'])[1]"));
		e2.click();
		Thread.sleep(2000);
		WebElement e3=driver.findElement(By.xpath("//div[@role='listbox']/child::div[4]"));
		e3.click();
		Thread.sleep(2000);
		WebElement e4=driver.findElement(By.xpath("//span[text()='View Cart']/parent::button"));
		e4.click();
		Thread.sleep(2000);
		driver.quit();
	}

}
