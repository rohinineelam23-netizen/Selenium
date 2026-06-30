package SeleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Iframep {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.hyrtutorials.com/p/frames-practice.html");
		Thread.sleep(4000);
		driver.manage().window().maximize();
		System.out.println(driver.getTitle());
		WebElement frame1=driver.findElement(By.id("frm1"));
		frame1.click();
		driver.switchTo().frame(frame1);
		WebElement dropdown1=driver.findElement(By.id("selectnav1"));
		Select s=new Select(dropdown1);
		s.selectByIndex(5);
		WebElement dropdown2=driver.findElement(By.id("course"));
		Select s1=new Select(dropdown2);
		s1.selectByValue("java");
		driver.switchTo().defaultContent();
		WebElement frame2=driver.findElement(By.id("frm2"));
		frame2.click();
		driver.switchTo().frame(frame2);
		WebElement dropdown3=driver.findElement(By.id("selectnav1"));
		Select s2=new Select(dropdown3);
		s2.selectByValue("Java");
		System.out.println(s2);
		driver.switchTo().defaultContent();
		WebElement frame3=driver.findElement(By.id("frm3"));
		frame3.click();
		WebElement dropdown4=driver.findElement(By.id("selectnav1"));
		Select s3=new Select(dropdown4);
		System.out.println(s3);
		driver.switchTo().defaultContent();
		System.out.println(driver.getTitle());
		//List<WebElement> framescount=driver.findElements(By.)
		
	}

}
