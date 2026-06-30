package m1.AB67Maven;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment119 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("file:///C:/Users/rohin/Downloads/learningHTML1.html");
		Thread.sleep(3000);
		WebElement e1=driver.findElement(By.xpath("/html/body/form[1]/input[1]"));
		e1.sendKeys("Rosy");
		Thread.sleep(2000);
		WebElement e2=driver.findElement(By.xpath("/html/body/form[2]/input[2]"));
		e2.click();
		WebElement e3=driver.findElement(By.xpath("(//input[@type='radio'][2])"));
		e3.click();
		WebElement e4=driver.findElement(By.xpath("//a"));
		e4.click();
		Thread.sleep(2000);
		driver.quit();
		
	}

}
