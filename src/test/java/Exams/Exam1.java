package Exams;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Exam1 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.ebay.com/");
		Thread.sleep(5000);
		driver.manage().window().maximize();
		WebElement e1=driver.findElement(By.xpath("//input[@placeholder='Search for anything']"));
		e1.sendKeys("watches");
		Thread.sleep(3000);
		List<WebElement> suggestions=driver.findElements(By.xpath("//ul[@role='listbox']//li[1]"));
	//	suggestions.get(0).click();
		for(WebElement e: suggestions)
		{
			suggestions.get(0).click();
		}
		Thread.sleep(5000);
		WebElement e2=driver.findElement(By.className("s-card__image"));
		e2.click();
		
		
		
		
	}

}
