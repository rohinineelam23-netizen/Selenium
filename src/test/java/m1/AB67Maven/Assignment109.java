package m1.AB67Maven;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment109 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com");
		Thread.sleep(3000);
		WebElement e1=driver.findElement(By.linkText("About"));
		System.out.println(e1.getText());
		WebElement e2=driver.findElement(By.linkText("Gmail"));
		System.out.println(e2.getText());
		WebElement e3=driver.findElement(By.linkText("Store"));
		System.out.println(e3.getText());
		WebElement e4=driver.findElement(By.linkText("Images"));
		System.out.println(e4.getText());
		e4.click();
		Thread.sleep(3000);
		
		driver.quit();
		
	}

}
