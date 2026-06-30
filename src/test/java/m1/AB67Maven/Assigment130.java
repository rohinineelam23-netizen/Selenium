package m1.AB67Maven;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assigment130 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://services2.passportindia.gov.in/forms/registration");
		Thread.sleep(3000);
	
		WebElement e1=driver.findElement(By.className("r-14lw9ot"));
		Select s=new Select(e1);
		s.selectByIndex(0);
		s.selectByVisibleText("Bhopal");
		s.selectByValue("26");
		
	}

}
