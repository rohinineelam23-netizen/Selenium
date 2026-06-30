package m1.AB67Maven;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment144 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
		Thread.sleep(5000);
		driver.manage().window().maximize();
		
		WebElement e1=driver.findElement(By.id("twotabsearchtextbox"));
		e1.sendKeys("shoes" + Keys.ENTER);
		Thread.sleep(2000);
		WebElement campusBrand = driver.findElement(
                By.xpath("//a[@aria-label='Apply the filter Campus to narrow results']/child::span")
        );
        campusBrand.click();
        
        System.out.println("Campus brand clicked");

        Thread.sleep(10000);

        driver.quit();
		
	}

}
