package m1.AB67Maven;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class A153 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://grotechminds.com/");
		driver.manage().window().maximize();
		Thread.sleep(4000);
		WebElement chatbotlaunch=driver.findElement(By.id("chat-bot-launcher-button"));
		chatbotlaunch.click();
		WebElement iframe=driver.findElement(By.id("chat-bot-iframe"));
		driver.switchTo().frame(iframe);
		Thread.sleep(7000);
		WebElement textbox=driver.findElement(By.id("textInput"));
		textbox.sendKeys("Rohini" + Keys.ENTER );	
	}

}
