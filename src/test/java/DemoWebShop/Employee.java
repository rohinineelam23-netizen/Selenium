package DemoWebShop;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Employee {
	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("file:///C:/Users/rohin/Downloads/employee_table_practice.html");
		List<WebElement> rows=driver.findElements(By.xpath("//tbody//tr"));
		System.out.println(rows.size());
		List<WebElement> columns=driver.findElements(By.xpath("//tbody//td[1]"));
		System.out.println(columns.size());
		List<WebElement> enames=driver.findElements(By.xpath("//th[text()='Name']"));
		System.out.println(enames);
		WebElement psal=driver.findElement(By.xpath("//td[text()='Priya']/following-sibling::td[2]"));
		System.out.println(psal.getText());
		WebElement kdept=driver.findElement(By.xpath("//td[text()='Kiran']/following-sibling::td[1]"));
		System.out.println(kdept.getText());
		WebElement name9=driver.findElement(By.xpath("//td[text()='92000']/preceding-sibling::td[2]"));
		System.out.println(name9.getText());
		List<WebElement> QAcount=driver.findElements(By.xpath("//td[text()='QA']"));
		System.out.println(QAcount.size());
		List<WebElement> DEVcount=driver.findElements(By.xpath("//td[text()='DEV']"));
		System.out.println(DEVcount.size());
		WebElement Anudept=driver.findElement(By.xpath("//td[text()='Anu']/following-sibling::td[1]"));
		System.out.println(Anudept);
		WebElement Rsal=driver.findElement(By.xpath("//td[text()='Rahul']/following-sibling::td[2]"));
		System.out.println(Rsal);
		List<WebElement> Names=driver.findElements(By.xpath("(//tbody)/child::tr//td[1]"));
		for(WebElement n:Names)
		{
			System.out.println(n.getText());
		}
		
		
		
		
	}

}
