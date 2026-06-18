package m1.AB67Maven;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment114 {
	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com");
		List<WebElement> links=driver.findElements(By.tagName("a"));
		System.out.println(links);
		System.out.println(links.get(1).getText());
		for(WebElement link : links )
		{
			System.out.println(link.getText());
		}
		
	}

}
