package m1.AB67Maven;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment135 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in");
		driver.manage().window().maximize();
		Thread.sleep(5000);
		WebElement e1=driver.findElement(By.id("twotabsearchtextbox"));
		e1.sendKeys("washing machines");
		Thread.sleep(3000);
		List<WebElement> suggestions=driver.findElements(By.xpath("(//div[@role='button'])"));
		suggestions.get(0).click();
		Thread.sleep(3000);
		driver.quit();
		
	}

}
