package SeleniumPractice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Prblm6 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in");
		Thread.sleep(5000);
		List<WebElement> links=driver.findElements(By.tagName("a"));
		System.out.println(links.get(0).getText());
		System.out.println(links.get(2).getText());
		for(WebElement link : links)
		{
			System.out.println(link.getText());
		}
	}

}
