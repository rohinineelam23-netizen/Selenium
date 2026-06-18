package m1.AB67Maven;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment116 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("file:///C:/Users/rohin/Downloads/learningHTML1.html");
		Thread.sleep(3000);
		List<WebElement> inputs=driver.findElements(By.tagName("input"));
		System.out.println(inputs.size());
		for(WebElement e: inputs)
		{
			System.out.println(e.getAttribute("type"));
		}
		
	}

}
