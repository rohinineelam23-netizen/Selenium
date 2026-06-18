package SeleniumPractice;

import org.openqa.selenium.chrome.ChromeDriver;

public class Chrome {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://chromewebstore.google.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		driver.quit();
		
	}

}
