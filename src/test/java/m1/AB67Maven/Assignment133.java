package m1.AB67Maven;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment133 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		Thread.sleep(3000);
		WebElement e1=driver.findElement(By.name("q"));
		e1.sendKeys("Lord ganesha");
		Thread.sleep(3000);
		List<WebElement> suggestions=driver.findElements(By.xpath("//ul[@role='listbox']//li"));
		System.out.println(suggestions.size());
		driver.quit();
		
	}

}
