package B25;

import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.IOException;

public class TestDemo  extends  TestBase{

    @Test(dataProvider = "searchData")
    void Test_google_search(String item,String exp) throws IOException {
        ExtentTest test = extent.createTest("TestCases for GoogleSearch " + item);
        test.info("Naviagted to Home page" + driver.getCurrentUrl());
        driver.findElement(By.name("q")).sendKeys(item, Keys.ENTER);
        test.info("enter the serach item : " +item);
        test.info("Click on the enter");

        if(exp.equalsIgnoreCase(driver.getTitle())){
            System.out.println("Test pass");
            test.pass("Test Pass");
        }
        else{
            System.out.println("Test Fail");
            test.fail("exp title" + exp + "i got" + driver.getTitle());
            test.addScreenCaptureFromPath(get_sc(exp));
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
