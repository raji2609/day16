import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class RelativeLoc {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.qa-practice.com/elements/checkbox/mult_checkbox");
		driver.manage().window().maximize();
		
		WebElement checkbox = driver.findElement(By.xpath("//input[@value=\"one\"]"));
        WebElement label = driver.findElement(RelativeLocator.with(By.tagName("label")).toRightOf(checkbox));
        
        System.out.println("Checkbox label: " + label.getText());  
        WebElement submitButton = driver.findElement(
                RelativeLocator.with(By.tagName("input")).below(checkbox));
        
        submitButton.click();
        driver.quit();

	}
	

}
