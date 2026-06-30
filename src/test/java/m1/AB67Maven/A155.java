package m1.AB67Maven;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class A155 {
	public static void main(String[] args) throws InterruptedException, IOException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		Thread.sleep(4000);
		driver.manage().window().maximize();
		List<WebElement> hyperlinks=driver.findElements(By.tagName("a"));
		for(WebElement h: hyperlinks)
		{
			System.out.println(h.getText());
		}
		for(WebElement h: hyperlinks)
		{
			String url=h.getAttribute("href");
			System.out.println(url);
		}
		URL u=new URL("https://about.google/?fg=1&utm_source=google-IN&utm_medium=referral&utm_campaign=hp-header");;
		HttpURLConnection con=(HttpURLConnection) u.openConnection();
		con.connect();
		int code=con.getResponseCode();
		if(code==200)
		{
			System.out.println("link is valid");
		}
		else
		{
			System.out.println(con.getResponseMessage());
			System.out.println(code);
		}
		
			/*	WebElement hyperlink1=driver.findElement(By.xpath("//a[text()='About']"));
		hyperlink1.click();
		WebElement hyperlink2=driver.findElement(By.xpath("//a[text()='Store']"));
		hyperlink2.click();*/
	}

}
