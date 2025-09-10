package B25;




import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class TestBase {

  public    ExtentReports extent;
    public static WebDriver driver;
    Logger logger;

    @BeforeMethod
    void setup(){
//        String reportPath = System.getProperty("user.dir") + "/reports/ExtentReport.html";
//        ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
//        ExtentReports extent = new ExtentReports();
//        extent.attachReporter(spark);

        logger = LogManager.getLogger(this.getClass());

        driver = new ChromeDriver();
        logger.info("open the browser");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.get("https://www.google.com/");
        logger.info("naviagted to url");

    }

    @BeforeSuite
    public void setupReport() {
        ExtentSparkReporter spark = new ExtentSparkReporter(System.getProperty("user.dir") + "/reports/ExtentReport.html");
        extent = new ExtentReports();
        extent.attachReporter(spark);
    }

    @AfterSuite
    public void tearDown() {
        extent.flush();
        if (driver != null) {
            driver.quit();
        }
    }

    static String get_sc(String exp) throws IOException {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File sf = ts.getScreenshotAs(OutputType.FILE);
        String path = "C:/Users/hp/IdeaProjects/Selenium_maven_project/sc/"+exp+".png";
        File df = new File(path);
        FileUtils.copyFile(sf,df);
        return path;





//        TakesScreenshot ts = (TakesScreenshot)driver;
//        File sfile = ts.getScreenshotAs(OutputType.FILE);
//        String lfpath = "C:/Users/hp/IdeaProjects/Selenium_maven_project/sc/"+exp+".png";
//        File df = new File(lfpath);
//        FileUtils.copyFile(sfile,df);
//        return lfpath;
    }
}
