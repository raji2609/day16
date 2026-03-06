
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FramesExample {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.tutorialspoint.com/selenium/practice/frames.php");
        WebElement frame = driver.findElement(By.xpath("//iframe[1]"));
        driver.switchTo().frame(frame);

        
        driver.findElement(By.linkText("Selenium Tutorial")).click();

        driver.close();
    }
}