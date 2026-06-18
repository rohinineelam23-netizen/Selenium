package m1.AB67Maven;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment113 {
	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("file:///C:/Users/rohin/Downloads/learningHTML1.html");
		List<WebElement> names=driver.findElements(By.tagName("input"));
		System.out.println(names.size());
		for(WebElement e : names) {
		    System.out.println(e.getAttribute("type"));
		}

		System.out.println("Total inputs: " + names.size());
	}

}
