
package apTests;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
//Selenium Imports
import java.util.logging.Level;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;

import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.remote.BrowserType;
///
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

public class TestCases {
    RemoteWebDriver driver;

    public TestCases() throws MalformedURLException {
        System.out.println("Constructor: TestCases");

        final DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setBrowserName(BrowserType.CHROME);
        driver = new RemoteWebDriver(new URL("http://localhost:8082/wd/hub"), capabilities);


        // Set browser to maximize and wait
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

    }

    public void endTest() {
        System.out.println("End Test: TestCases");
        driver.close();
        driver.quit();

    }

    public void testCase01() {
        System.out.println("Start Test case: testCase01");
        driver.get("https://www.wikipedia.org");
        String currentUrl = driver.getCurrentUrl();

        if(currentUrl.contains("wikipedia")){
            System.out.println("Test Case Pass : URL contains wikipedia text in it");
        }else{
            System.out.println("Test Case Fail : URL does not contains wikipedia text in it");
        }
               
        System.out.println("end Test case: testCase01");
    }

    public void testCase02(){
        System.out.println("Start Test case: testCase02");
        driver.get("https://www.wikipedia.org");

        String header = driver.findElement(By.xpath("//span[@class='central-textlogo__image sprite svg-Wikipedia_wordmark']")).getText();

        if(header.toLowerCase().contains("wikipedia")){
            System.out.println("Test Case Pass : Header contains wikipedia text in it");
        }else{
            System.out.println("Test Case Fail : Header does not contains wikipedia text in it");
        }

        String terms = driver.findElement(By.linkText("Terms of Use")).getText();
        String privacy = driver.findElement(By.linkText("Privacy Policy")).getText();

        if(terms.contains("Terms of Use") && privacy.contains("Privacy Policy")){
            System.out.println("Test Case Pass : Footer contains 'Terms of Use' and 'Privacy Policy' text in it");

        }else{
            System.out.println("Test Case Fail : Footer does not contains 'Terms of Use' and 'Privacy Policy' text in it");
        } 
        System.out.println("end Test case: testCase02");

    }

    public void testCase03() {
        System.out.println("Start Test case: testCase03");
        driver.get("https://www.wikipedia.org");
       WebElement searchBar = driver.findElement(By.id("searchInput"));
       searchBar.sendKeys("apple");
       driver.findElement(By.partialLinkText(" Inc.")).click();
       List<WebElement> founders = driver.findElements(By.xpath("//*[@id='mwDg']/tbody/tr[9]/td/div/ul/li"));
        int count=0;
       for(WebElement founder : founders){
        if(founder.getText().toLowerCase().contains("steve jobs")){
            System.out.println("Test Case Pass : Steve Jobs is listed in founders list");
            count++;
            break;
        }
       }
       if(count==0){
        System.out.println("Test Case Pass : Steve Jobs is not listed in founders list");
    }
               
        System.out.println("end Test case: testCase03");
    }

    public void testCase04() throws InterruptedException {
        System.out.println("Start Test case: testCase04");
        driver.get("https://www.wikipedia.org");
       WebElement searchBar = driver.findElement(By.id("searchInput"));
       searchBar.sendKeys("microsoft");
       driver.findElement(By.xpath("//a[@href='https://en.wikipedia.org/wiki/Microsoft']")).click();
       List<WebElement> founders = driver.findElements(By.xpath("//*[@id='mwDQ']/tbody/tr[9]/td/div/ul/li/a"));
        int count=0;
        
       for(WebElement founder : founders){
        if(founder.getText().toLowerCase().contains("bill gates")){
            System.out.println("Test Case Pass : Bill Gates is listed in founders list");
            founder.click();
            count++;
        
            break;
        }
       }
       if(count==0){
        System.out.println("Test Case Pass : Steve Jobs is not listed in founders list");
    }
    Thread.sleep(2000);
    String currentUrl= driver.getCurrentUrl();
    if(currentUrl.contains("Bill_Gates")){
        System.out.println("Test Case Pass : URL contains Bill_Gates text in it");
    }else{
        System.out.println("Test Case Pass : URL does not contains Bill_Gates text in it");
    }

               
        System.out.println("end Test case: testCase04");
    }
    public void testCase05() {
        System.out.println("Start Test case: testCase05");
        driver.get("https://en.wikipedia.org/");
        driver.findElement(By.id("vector-main-menu-dropdown-checkbox")).click();
        driver.findElement(By.linkText("About Wikipedia")).click();
        String currentUrl = driver.getCurrentUrl();

        if(currentUrl.contains("About")){
            System.out.println("Test Case Pass : URL contains About text in it");
        }else{
            System.out.println("Test Case Fail : URL does not contains About text in it");
        }
               
        System.out.println("end Test case: testCase05");
    }

}

