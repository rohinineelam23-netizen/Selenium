package SeleniumPractice;
import java.util.Iterator;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class AmazonCart {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.ebay.com/");
		driver.manage().window().maximize();
		Thread.sleep(5000);
		WebElement e1=driver.findElement(By.xpath("//input[@aria-label='Search for anything']"));
		e1.sendKeys("toys");
		Thread.sleep(4000);
		WebElement e2=driver.findElement(By.xpath("//ul[@role='listbox']//li[1]"));
		e2.click();
		Thread.sleep(4000);
		WebElement e3=driver.findElement(By.xpath("(//a[contains(@class,'s-card__link')])[1]"));
		e3.click();
		Thread.sleep(8000);
		Set<String> wh=driver.getWindowHandles();
		Iterator<String> a=wh.iterator();
		String parent=a.next();
		String child=a.next();
		driver.switchTo().window(child);
		WebElement e4=driver.findElement(By.id("//a[@id='atcBtn_btn_1']"));
		e4.click();
		Thread.sleep(2000);
		driver.quit();		
	}
}
