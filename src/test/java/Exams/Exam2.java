package Exams;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class Exam2 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.hopscotch.in/");
		Thread.sleep(5000);
		WebElement e=driver.findElement(By.linkText("Account"));
		e.click();
		WebElement e1=driver.findElement(By.xpath("//button[@aria-label='Sign in to your account']"));
		e1.click();
		Thread.sleep(1000);
		//WebElement e2=driver.findElement(By.xpath("//a[text()='Join us']"));
		WebElement e2=driver.findElement(By.xpath("//a[text()='Join us']"));
		e2.click();
		WebElement e3=driver.findElement(By.xpath("(//input)[1]"));
		e3.sendKeys("Rohini");
		Thread.sleep(1000);
		WebElement e4=driver.findElement(By.xpath("(//input)[2]"));
		e4.sendKeys("rohinineelam23@gmail.com");
		Thread.sleep(1000);
		WebElement e5=driver.findElement(By.xpath("(//input)[3]"));
		e5.sendKeys("9848636319");
		Thread.sleep(1000);
		WebElement e6=driver.findElement(By.xpath("(//button)[3]"));
		e6.sendKeys("9848636319");
		Thread.sleep(1000);
		driver.quit();
	}
}
