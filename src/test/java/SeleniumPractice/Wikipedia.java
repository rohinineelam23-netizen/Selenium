package SeleniumPractice;

import org.openqa.selenium.chrome.ChromeDriver;

public class Wikipedia {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.wikipedia.org/");
		driver.manage().window().maximize();
		String title=driver.getTitle();
		System.out.println(title);
		Thread.sleep(3000);
		driver.quit();
		
	}

}
