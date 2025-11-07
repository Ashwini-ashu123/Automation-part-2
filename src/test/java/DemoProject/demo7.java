package DemoProject;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.*;
import io.github.bonigarcia.wdm.WebDriverManager;

public class demo7 {
	 WebDriver driver;

	    @Parameters("browser")
	    @BeforeMethod
	    public void setup(String browser) {
	        if (browser.equalsIgnoreCase("chrome")) {
	            WebDriverManager.chromedriver().setup();
	            driver = new ChromeDriver();
	        } else if (browser.equalsIgnoreCase("firefox")) {
	            WebDriverManager.firefoxdriver().setup();
	            driver = new FirefoxDriver();
	        }
	        driver.manage().window().maximize();
	    }

	    @Test
	    public void performDemo6Test() {
	        driver.navigate().to("https://www.globalsqa.com/demo-site/select-dropdown-menu/?utm_source");

	        WebElement SelectTag = driver.findElement(By.tagName("Select"));
	        SelectTag.click();
	        Select sel = new Select(SelectTag);
	        sel.selectByValue("IND");
	        System.out.println("IND is selected");

	        JavascriptExecutor js = (JavascriptExecutor) driver;
	        js.executeScript("arguments[0].value='IND'; arguments[0].dispatchEvent(new Event('change'));", SelectTag);
	        js.executeScript("arguments[0].value='MEX'; arguments[0].dispatchEvent(new Event('change'));", SelectTag);
	        System.out.println("Dropdown changed via JS");

	        driver.switchTo().newWindow(WindowType.TAB);
	        driver.get("https://www.w3schools.com/");
	        WebElement vul = driver.findElement(By.xpath("//h2[contains(text(),'Vue')]"));
	        js.executeScript("arguments[0].scrollIntoView();", vul);

	        driver.switchTo().newWindow(WindowType.TAB);
	        driver.get("https://www.globalsqa.com/demo-site/draganddrop/#Photo%20Manager");
	        driver.findElement(By.id("Accepted Elements")).click();

	        driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@src='../../demoSite/practice/droppable/accepted-elements.html']")));
	        System.out.println("Frame is clicked");
	        WebElement sourceElement = driver.findElement(By.id("draggable"));
	        WebElement targetElement = driver.findElement(By.id("droppable"));
	        new Actions(driver).dragAndDrop(sourceElement, targetElement).perform();

	        String actualText = targetElement.getText();
	        Assert.assertEquals(actualText, "Dropped!");
	        System.out.println("Drag and Drop done successfully!");
	    }

	    @AfterMethod
	    public void tearDown() {
	        driver.quit();
	    }
	}


