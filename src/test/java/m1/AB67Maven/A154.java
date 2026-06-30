package m1.AB67Maven;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class A154 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.irctc.co.in/nget/train-search");
		Thread.sleep(4000);
		driver.manage().window().maximize();
		WebElement clickingonenglish=driver.findElement(By.xpath("//button[text()='English']"));
		clickingonenglish.click();
		Thread.sleep(4000);
		WebElement searchfrom=driver.findElement(By.xpath("(//input[@role='searchbox'])[1]"));
		searchfrom.sendKeys("Delhi");
		Thread.sleep(2000);
		searchfrom.sendKeys(Keys.ARROW_DOWN);
		searchfrom.sendKeys(Keys.ENTER);
		WebElement searchto=driver.findElement(By.xpath("(//input[@role='searchbox'])[2]"));
		searchto.sendKeys("Jaipur");
		Thread.sleep(2000);
		searchto.sendKeys(Keys.ARROW_DOWN);
		searchto.sendKeys(Keys.ENTER);
		WebElement datesearch=driver.findElement(By.xpath("(//input[@type='text'])[3]"));
		datesearch.click();
		WebElement date=driver.findElement(By.xpath("//a[text()='30']"));
		date.click();
		Thread.sleep(4000);
		WebElement searchtrains=driver.findElement(By.xpath("//button[contains(text(),'Search Trains')]"));
		searchtrains.click();
		Thread.sleep(4000);
		List<WebElement> Trainnames=driver.findElements(By.xpath("//div[@class='col-sm-5 col-xs-11 train-heading']/strong"));
		for(WebElement tn :Trainnames)
		{
			System.out.println(tn.getText());
		}
		
	}

}
