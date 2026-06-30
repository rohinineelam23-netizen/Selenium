package DemoWebShop;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class Employee2 {
	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("file:///C:/Users/rohin/Downloads/employee_table_practice.html");
		List<WebElement> dept=driver.findElements(By.xpath("(//tr)/td[3]"));
		System.out.println("Dept Count = " + dept.size());
		for(WebElement d: dept)
		{
			System.out.println("[" + d.getText() + "]");
		}
		List<WebElement> sal=driver.findElements(By.xpath("//tr//td[4]"));
		for(WebElement s: sal)
		{
			System.out.println(s.getText());
		}	
	}

}
