package SeleniumPractice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleI {
	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com");
		WebElement e1=driver.findElement(By.id("APjFqb"));
		e1.sendKeys("India");
		String title=driver.getTitle();
		System.out.println(title);
		List<WebElement> links=driver.findElements(By.tagName("a"));
		System.out.println(links.size());
		System.out.println();
		for(WebElement e: links)
		{
			System.out.println(e.());
		}
	}

}
