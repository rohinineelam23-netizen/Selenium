package m1.AB67Maven;

import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment105 {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://grotechminds.com/");
		Thread.sleep(3000);
		driver.close();
	}
}
