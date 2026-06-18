package m1.AB67Maven;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment115 {
	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com");
		List<WebElement> link=driver.findElements(By.tagName("a"));
		System.out.println(link.size());
		for(WebElement e : link)
		{
			System.out.println(e.getAttribute("href"));
		}
	}

}
