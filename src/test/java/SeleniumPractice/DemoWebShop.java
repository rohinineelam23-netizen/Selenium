package SeleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoWebShop {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(4000);
		driver.manage().window().maximize();
		WebElement e1=driver.findElement(By.xpath("(//li[@class='inactive']/child::a)[1]"));
		Thread.sleep(3000);
		WebElement e2=driver.findElement(By.xpath("((//li[@class='inactive'])[1])/following-sibling::li[6]/child::a"));
		System.out.println(e2.getText());
		e2.click();
		
	}

}
