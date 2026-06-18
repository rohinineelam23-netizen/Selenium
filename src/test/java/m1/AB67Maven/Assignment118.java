package m1.AB67Maven;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment118 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("file:///C:/Users/rohin/Downloads/learningHTML1.html");
		Thread.sleep(3000);
		WebElement e=driver.findElement(By.xpath("/html/body/form[1]/input[1]"));
		e.sendKeys("Rohini");
		WebElement e1=driver.findElement(By.xpath("//input[@value=\"Girl\"]"));
		e1.click();
		WebElement e3=driver.findElement(By.xpath("//a[text()='Click to know about us']"));
		e3.click();
		
	}

}
