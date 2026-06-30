package m1.AB67Maven;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assignment129 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in");
		Thread.sleep(3000);
		WebElement e1=driver.findElement(By.id("searchDropdownBox"));
		Select s=new Select(e1);
		s.selectByValue("search-alias=alexa-skills");
	}

}
