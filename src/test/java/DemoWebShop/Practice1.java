package DemoWebShop;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practice1 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(4000);
		driver.manage().window().maximize();
		//WebElement e1=driver.findElement(By.xpath("(//li[@class='inactive'][7])"));
		//Thread.sleep(5000);
		WebElement e2=driver.findElement(By.xpath("(//li[@class='inactive'][7])/preceding-sibling::li[6]/a"));
		e2.click();
		Thread.sleep(2000);
		driver.quit();
	}

}
