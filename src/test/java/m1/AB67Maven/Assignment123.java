package m1.AB67Maven;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Assignment123 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://grotechminds.com/");
		Thread.sleep(6000);
		WebElement e=driver.findElement(By.linkText("Courses"));
		Actions a=new Actions(driver);
		a.doubleClick(e).perform();
		Thread.sleep(2000);
		driver.quit();
	}

}
