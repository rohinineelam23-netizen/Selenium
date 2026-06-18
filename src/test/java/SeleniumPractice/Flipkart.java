package SeleniumPractice;

import org.openqa.selenium.chrome.ChromeDriver;

public class Flipkart {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com");
		driver.manage().window().maximize();
		String url=driver.getCurrentUrl();
		System.out.println(url);
		Thread.sleep(2000);
		driver.quit();
	}

}
