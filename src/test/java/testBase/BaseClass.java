
package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {

    public static WebDriver driver;
    public Logger logger;
    public Properties p;

    @BeforeClass(groups= {"sanity","Regression","Datadrivern"})
    @Parameters({"os", "browser"})
    public void setup(String os, String br) throws IOException {

        logger = LogManager.getLogger(this.getClass());

        logger.info("***** Starting Test Execution *****");

        FileReader file = new FileReader(
                "./src/test/resources/config.properties");

        p = new Properties();
        p.load(file);
        file.close();

        switch (br.toLowerCase()) {

        case "chrome":
            driver = new ChromeDriver();
            break;

        case "edge":
            driver = new EdgeDriver();
            break;

        default:
            throw new IllegalArgumentException(
                    "Invalid browser name: " + br);
        }

        driver.manage().deleteAllCookies();

        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(10));

        driver.manage().window().maximize();

        driver.get(p.getProperty("appURL"));

        logger.info("Browser launched successfully");
        logger.info("Application URL opened successfully");
    }

    @AfterClass
    public void tearDown() {

        logger.info("Closing browser");

        if (driver != null) {
            driver.quit();
        }
    }

    public String randomString() {
        return RandomStringUtils.randomAlphabetic(5);
    }

    public String randomNumber() {
        return RandomStringUtils.randomNumeric(10);
    }

    public String randomAlphaNumeric() {

        String generatedString =
                RandomStringUtils.randomAlphabetic(5);

        String generatedNumber =
                RandomStringUtils.randomNumeric(10);

        return generatedString + generatedNumber;
    }

    public String captureScreenshot(String tname) {

        String timeStamp = new SimpleDateFormat(
                "yyyyMMdd_HHmmss").format(new Date());

        String folderPath = System.getProperty("user.dir")
                + File.separator + "screenshot";

        File folder = new File(folderPath);

        if (!folder.exists()) {
            folder.mkdirs();
        }

        String targetFilePath = folderPath
                + File.separator + tname + "_"
                + timeStamp + ".png";

        TakesScreenshot ts = (TakesScreenshot) driver;

        File sourceFile = ts.getScreenshotAs(OutputType.FILE);

        try {
            java.nio.file.Files.copy(
                    sourceFile.toPath(),
                    new File(targetFilePath).toPath(),
                    java.nio.file.StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            e.printStackTrace();
        }

        return targetFilePath;
    }
}
