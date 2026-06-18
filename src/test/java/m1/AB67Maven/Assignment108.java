package m1.AB67Maven;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment108 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.com/ap/signin");
		Thread.sleep(3000);
		WebElement el=driver.findElement(By.name("email"));
		el.sendKeys("rohinineelam19@gmail.com");
		WebElement e2=driver.findElement(By.name("password"));
		e2.sendKeys("rohini@1234");
		WebElement e3=driver.findElement(By.id("signInSubmit"));
		e3.click();
	}

}
