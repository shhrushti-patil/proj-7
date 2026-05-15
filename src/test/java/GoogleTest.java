import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.junit.jupiter.api.Test;

public class GoogleTest {
    @Test
    public void openWebsite() throws InterruptedException {
        // WebDriverManager can be used here, but for lab simplicity:
        WebDriver driver = new ChromeDriver();

        driver.get("https://www.google.com");
        System.out.println("Title: " + driver.getTitle());

        Thread.sleep(3000); // Wait for 3 seconds to see the result
        driver.quit();
    }
}
