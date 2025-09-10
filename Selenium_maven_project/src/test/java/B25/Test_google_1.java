package B25;

import B25.MyListener;
import B25.TestBase;
import POM.Google_home_page;
import com.aventstack.extentreports.ExtentReports;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentTest;

import java.io.IOException;

@Listeners(MyListener.class)
public class Test_google_1 extends TestBase {

    @Test(dataProvider = "searchData")
    public void Test_(String item, String exp) throws IOException {

        ExtentTest test = extent.createTest(item + " Test");

        Google_home_page gp = new Google_home_page(driver);
        test.info("Navigated to Google Home Page");

        gp.serach_item(item); // enters text
        test.info("Entered the search item = " + item);

        gp.clickserach_button();
        test.info("Clicked on the search button");

        String actualTitle = driver.getTitle();
        if (actualTitle.equals(exp)) {
            System.out.println("Test Pass: " + actualTitle);
            test.pass("Test Passed ✅ | Title: " + actualTitle);
        } else {
            System.out.println("Test Fail: " + actualTitle);
            test.fail("Test Failed ❌ | Expected: " + exp + " | Actual: " + actualTitle);
          test.addScreenCaptureFromPath( get_sc(exp));

        }


    }

    @DataProvider(name = "searchData")
    public Object[][] data_driven() {
        return new Object[][]{
                {"Books", "Books - Google Search"},
                {"Selenium", "Selenium - Google Search"},
                {"Java", "Java - Google Search"}
        };
    }
}
