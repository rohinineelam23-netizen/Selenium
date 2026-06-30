package m1.AB67Maven;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assignment131 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://grotechminds.com/registeration-form/");
		Thread.sleep(5000);
		/*WebElement e1=driver.findElement(By.className("select2-hidden-accessible"));
		Select s=new Select(e1);
		s.selectByIndex(1);
		Thread.sleep(1000);
		s.selectByValue("female");
		Thread.sleep(1000);
		s.selectByVisibleText("Male");
		Thread.sleep(1000);*/
		WebElement e2=driver.findElement(By.id("state"));
		Select s1=new Select(e2);
		s1.selectByIndex(1);
		/*Thread.sleep(1000);
		s1.selectByValue("jammuKashmir");
		Thread.sleep(1000);*/
		s1.selectByVisibleText("Bihar");
		Thread.sleep(1000);
		
		
		

		
	}

}
