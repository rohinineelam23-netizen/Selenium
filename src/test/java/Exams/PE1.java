package Exams;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PE1 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.ebay.com/");
		Thread.sleep(5000);
		driver.manage().window().maximize();
		WebElement searchbox=driver.findElement(By.xpath("//input[@placeholder='Search for anything']"));
		searchbox.sendKeys("toys");
		WebElement searchclick=driver.findElement(By.xpath("//span[text()='Search']"));
		searchclick.click();
		WebElement productclick=driver.findElement(By.xpath("//span[text()='3 in 1 Dinosaur Transport Truck-Transformable to Robot-With 12 Dinosaur Figures']"));
		productclick.click();
		String parent=driver.getWindowHandle();
		Set<String> allwindows=driver.getWindowHandles();
		for(String id: allwindows)
		{
			if(!id.equals(parent))
			{
				driver.switchTo().window(id);
			}
		}
		//WebElement productclick=driver.findElement(By.xpath("//span[text()='3 in 1 Dinosaur Transport Truck-Transformable to Robot-With 12 Dinosaur Figures']"));
		//productclick.click();
		WebElement AddToCart=driver.findElement(By.xpath("//span[text()='Add to cart']"));
		AddToCart.click();
		Thread.sleep(2000);
		WebElement Checkout=driver.findElement(By.xpath("//span[text()='Checkout 1 item']"));
		Checkout.click();
		WebElement Continuetogoog=driver.findElement(By.xpath("//span[text()='Continue with Google']"));
		Continuetogoog.click();
		
	}

}
