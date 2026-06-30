package m1.AB67Maven;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class A148 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(4000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		WebElement Login=driver.findElement(By.xpath("//a[text()='Log in']"));
		Login.click();
		Thread.sleep(2000);
		WebElement Email=driver.findElement(By.id("Email"));
		Email.sendKeys("rohinineelam98@gmail.com");
		Thread.sleep(2000);
		WebElement pswd=driver.findElement(By.id("Password"));
		pswd.sendKeys("Rohini98@");
		Thread.sleep(2000);
		WebElement Login2=driver.findElement(By.xpath("//input[@value='Log in']"));
		Login2.click();
		WebElement search=driver.findElement(By.id("small-searchterms"));
		search.sendKeys("computer");
		Thread.sleep(2000);
		WebElement searchclick=driver.findElement(By.xpath("//input[@value='Search']"));
		searchclick.click();
		Thread.sleep(2000);
		WebElement prodclick=driver.findElement(By.xpath("(//h2[@class='product-title']/a)[1]"));
		prodclick.click();
		Thread.sleep(2000);
		WebElement Addtocart=driver.findElement(By.id("add-to-cart-button-72"));
		Addtocart.click();
		Thread.sleep(5000);
		WebElement opencart=driver.findElement(By.xpath("//span[text()='Shopping cart']"));
		opencart.click();
		Thread.sleep(2000);
		WebElement quantity1=driver.findElement(By.className("qty-input"));
		quantity1.clear();
		Thread.sleep(4000);
		quantity1.sendKeys("2");
		Thread.sleep(2000);
		WebElement updatecart=driver.findElement(By.xpath("//input[@value='Update shopping cart']"));
		updatecart.click();
		Thread.sleep(2000);
	}
}
