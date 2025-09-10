package StepDefinition;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;
import org.openqa.selenium.*;

import org.junit.Assert;

public class LoginSteps {
    WebDriver driver;

    @Given("the user is on the login page")
    public void the_user_is_on_the_login_page() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.get("https://demowebshop.tricentis.com/");
        driver.findElement(By.linkText("Log in")).click();
    }

    @When("the user enters username {string} and password {string}")
    public void the_user_enters_username_and_password(String username, String password) {
        driver.findElement(By.id("Email")).clear();
        driver.findElement(By.id("Email")).sendKeys(username);
        driver.findElement(By.id("Password")).clear();
        driver.findElement(By.id("Password")).sendKeys(password);
    }

    @And("clicks the login button")
    public void clicks_the_login_button() {
        driver.findElement(By.xpath("(//input[@type='submit'])[2]")).click();
    }

    @Then("the user should be redirected to the account {string}")
    public void the_user_should_be_redirected_to_the_account(String username) {
        try {
            WebElement accountLink = driver.findElement(By.linkText(username));
            Assert.assertTrue(accountLink.isDisplayed());
            System.out.println("✅ User logged in successfully: " + username);
        } catch (Exception e) {
            System.out.println("❌ User login failed for: " + username);
            Assert.fail("Login failed for: " + username);
        } finally {
            driver.quit();
        }
    }
}
