
package rahulshettyacademy.TestComponnents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxDriverLogLevel;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import rahulshettyacademy.pageobjects.LandingPage;

public class BaseTest {

	// ✅ STATIC driver (already correct)
	public static WebDriver driver;
	public LandingPage landing;

	public WebDriver initializeDriver() throws IOException {

        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream(
                System.getProperty("user.dir")
                        + "/src/main/java/rahulshettyacademy/resources/GlobalData.properties");
        prop.load(fis);
        

String browserName = System.getProperty("browser") != null
        ? System.getProperty("browser")
        : prop.getProperty("browser");

         //prop.getProperty("browser");

        if (browserName.contains("chrome")) {
        	ChromeOptions options = new ChromeOptions();
            
            if(browserName.contains("headless")) {
            options.addArguments("headless");
            }
            driver = new ChromeDriver(options);
            driver.manage().window().setSize(new Dimension(1440, 900));
        } else if (browserName.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
            driver.manage().window().maximize();
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        return driver;
    }

	// ✅ ✅ ADD THIS METHOD (THIS FIXES YOUR ERROR PERMANENTLY)
	public static List<HashMap<String, String>> getJsonDataToMap(String filePath) throws IOException {

		String jsonContent = FileUtils.readFileToString(new File(filePath), StandardCharsets.UTF_8);

		ObjectMapper mapper = new ObjectMapper();
		return mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, String>>>() {
		});
	}

	public String getScreenshot(String testCaseName, WebDriver driver) throws IOException {

		File reportDir = new File(System.getProperty("user.dir") + "/reports");
		if (!reportDir.exists()) {
			reportDir.mkdirs();
		}

		TakesScreenshot ts = (TakesScreenshot) driver;
		File source = ts.getScreenshotAs(OutputType.FILE);

		File destination = new File(reportDir + "/" + testCaseName + ".png");
		FileUtils.copyFile(source, destination);

		return destination.getAbsolutePath();
	}

	@BeforeMethod(alwaysRun = true)
	public LandingPage launchApplication() throws IOException {
		driver = initializeDriver();
		landing = new LandingPage(driver);
		landing.goTo();
		return landing;
	}

	@AfterMethod(alwaysRun = true)
	public void teardown() {
		if (driver != null) {
			driver.quit();
		}
	}
}
