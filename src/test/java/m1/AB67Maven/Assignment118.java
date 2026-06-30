package m1.AB67Maven;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment118 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("file:///C:/Users/rohin/Downloads/learningHTML1.html");
		Thread.sleep(3000);
		WebElement e1=driver.findElement(By.xpath("(//input)[4]"));
		e1.sendKeys("Rosy");
		Thread.sleep(3000);
		driver.quit();
	}

}
