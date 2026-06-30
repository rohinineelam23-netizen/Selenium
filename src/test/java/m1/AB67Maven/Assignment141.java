package m1.AB67Maven;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Assignment141 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.ebay.com/");
		Thread.sleep(4000);
		driver.manage().window().maximize();
		WebElement e1=driver.findElement(By.xpath("//input[@placeholder='Search for anything']"));
		e1.sendKeys("toys");
		WebElement e2=driver.findElement(By.id("gh-search-btn"));
		e2.click();
		Thread.sleep(4000);
		WebElement e3=driver.findElement(By.xpath("(//a[contains(@class,'s-card__link')])[3]"));
		Thread.sleep(6000);
		Actions act=new Actions(driver);
		act.moveToElement(e3).click().perform();
		e3.click();
		Thread.sleep(4000);
		driver.quit();
	}

}
