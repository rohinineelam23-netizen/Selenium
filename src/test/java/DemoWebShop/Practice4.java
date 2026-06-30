package DemoWebShop;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practice4 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		Thread.sleep(4000);
		WebElement search=driver.findElement(By.xpath("//textarea[@id='APjFqb']"));
		search.sendKeys("India");
		Thread.sleep(3000);
		search.click();
		List<WebElement> suggestions=driver.findElements(By.xpath("//ul[@role='listbox']/li"));
		for(WebElement s: suggestions)
		{
			System.out.println(s.getText());
		}
		int count=suggestions.size();
		Thread.sleep(3000);
		System.out.println(count);
		suggestions.get(0).click();
		//suggestions.get(count-1).click();
		
	
		
	}

}
