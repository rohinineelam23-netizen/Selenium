package ClassPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practice1 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.bseindia.com/markets/equity/equitysensexstream");
		Thread.sleep(4000);
		WebElement e1=driver.findElement(By.xpath("//b[contains(text(),'ADANIPORTS')]/ancestor::td/preceding-sibling::td"));
		System.out.println(e1.getText());
		
	}

}
