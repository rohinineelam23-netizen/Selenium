package m1.AB67Maven;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Assignment124 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/drag_and_drop");
		Thread.sleep(5000);
		WebElement e1=driver.findElement(By.id("column-a"));
		WebElement e2=driver.findElement(By.id("column-b"));
		Actions a=new Actions(driver);
		a.dragAndDrop(e1, e2).perform();
		Thread.sleep(3000);
	}

}
