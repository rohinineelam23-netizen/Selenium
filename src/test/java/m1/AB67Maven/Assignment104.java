package m1.AB67Maven;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Assignment104 {
	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		System.out.println("Chrome browser launched");
		FirefoxDriver driver1=new FirefoxDriver();
		System.out.println("Firefox browser launched");
		EdgeDriver driver2=new EdgeDriver();
		System.out.println("Edge browser launched");
	}

}
