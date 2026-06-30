package SeleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragnDrop {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://demo.guru99.com/test/drag_drop.html");
        Thread.sleep(5000);

        WebElement source = driver.findElement(By.xpath("(//a[@class='button button-orange'])[5]"));
        WebElement target = driver.findElement(By.id("amt7"));

        Actions a = new Actions(driver);
        a.dragAndDrop(source, target).perform();
        Thread.sleep(4000);

        driver.quit();
	}

}
