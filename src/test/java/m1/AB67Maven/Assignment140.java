package m1.AB67Maven;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment140 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.airindia.com/");
		driver.manage().window().maximize();
		Thread.sleep(5000);
		WebElement e1=driver.findElement(By.id("onetrust-accept-btn-handler"));
		e1.click();
		System.out.println("e1 is clicked");
		Thread.sleep(2000);
		driver.quit();
		
	}

}
