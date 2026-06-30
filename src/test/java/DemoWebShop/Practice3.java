package DemoWebShop;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practice3 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
		Thread.sleep(5000);
		driver.manage().window().maximize();
		WebElement Hellosignin=driver.findElement(By.xpath("//span[text()='Hello, sign in']"));
		Hellosignin.click();
		WebElement mail=driver.findElement(By.xpath("//input[@name='email']"));
		mail.sendKeys("rohinineelam19@gmail.com");
		WebElement continuebtn=driver.findElement(By.xpath("//input[@aria-labelledby='continue-announce']"));
		continuebtn.click();
		Thread.sleep(3000);
		WebElement pswd=driver.findElement(By.xpath("//input[@type='password']"));
		pswd.sendKeys("Rohini@9848");
		WebElement signin=driver.findElement(By.xpath("//input[@aria-labelledby='auth-signin-button-announce']"));
		signin.click();
		driver.quit();
	}

}
