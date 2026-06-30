package SeleniumPractice;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class A147Test {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		Thread.sleep(5000);
		driver.manage().window().maximize();
		List<WebElement> rows=driver.findElements(By.xpath("(//tbody)[1]/tr[position()>1]"));
		for(WebElement r :rows)
		{
			System.out.println(r.getText());
		}
		
		List<WebElement> e2=driver.findElements(By.xpath("((//tbody)[1])/descendant::th"));
		for(WebElement b : e2)
		{
			System.out.println(b.getText());
		}
		System.out.println(e2.size());
		Thread.sleep(4000);
		List<WebElement> e3=driver.findElements(By.xpath("((//tbody)[1])/child::tr/descendant::td[1]"));
		for(WebElement bn:e3)
		{
			System.out.println(bn.getText());
		}
		WebElement author=driver.findElement(By.xpath("//td[text()='Learn Selenium']/following-sibling::td[1]"));
		System.out.println("Author of Learn Selenium is:" + " " + author.getText());
		WebElement price=driver.findElement(By.xpath("//td[contains(text(),'Master In Java')]/following-sibling::td[3]"));
		System.out.println(price.getText());
		List<WebElement> subject=driver.findElements(By.xpath("((//tbody)[1])/descendant::th[3]"));
		for(WebElement b: subject)
		{
			System.out.println(b.getText());	
		}
		List<WebElement> bname=driver.findElements(By.xpath("//td[text()='Selenium']/preceding-sibling::td[2]"));
		for(WebElement bn: bname)
		{
			System.out.println(bn.getText());
		}
		List<WebElement> bnames=driver.findElements(By.xpath("(//tbody)[1]/child::tr/descendant::td[4]"));
		for(WebElement bs: bnames)
		{
			System.out.println(bs.getText());
			int p=Integer.parseInt(bs.getText());
			if(p>=1000)
			{
				WebElement book = bs.findElement(By.xpath("preceding-sibling::td[3]"));
				System.out.println(book.getText());
			}
		}
		
	}
}

