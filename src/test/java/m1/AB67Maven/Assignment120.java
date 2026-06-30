package m1.AB67Maven;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Assignment120 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in");
		Thread.sleep(5000);
		WebElement e=driver.findElement(By.xpath("//span[contains(text(),'EN')]"));
		Thread.sleep(3000);
		Actions a1=new Actions(driver);
		a1.moveToElement(e).perform();
		Thread.sleep(3000);
		
	}

}
