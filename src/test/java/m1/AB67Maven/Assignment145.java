package m1.AB67Maven;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class Assignment145 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("file:///C:/Users/rohin/Downloads/employee.html");
		List<WebElement> e1=driver.findElements(By.xpath("(//tbody)/child::tr"));
		Thread.sleep(5000);
		System.out.println(e1.size());
		List<WebElement> e2=driver.findElements(By.xpath("(//tr)/child::th"));
		Thread.sleep(2000);
		System.out.println(e2.size());
		List<WebElement> e3=driver.findElements(By.xpath("//td[text()='QA']"));
		System.out.println(e3.size());
		WebElement e4=driver.findElement(By.xpath( " //td[text()='Ram']/following-sibling::td[2]"));
		System.out.println(e4.getText());
		WebElement dept=driver.findElement(By.xpath("//td[text()='Neha']/following-sibling::td[1]"));
		System.out.println(dept.getText());
		List<WebElement> sal=driver.findElements(By.xpath("//td[text()='80000']"));
		System.out.println(sal.size());
		List<WebElement> e5=driver.findElements(By.xpath("(//tr)/child::td[1]"));
		for(WebElement n:e5)
		{
			System.out.println(n.getText());
		}	
	}

}
