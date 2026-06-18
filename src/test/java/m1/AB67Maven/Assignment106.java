package m1.AB67Maven;

import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment106 {
	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com");
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl()); 
		driver.quit();
		
	}

}
