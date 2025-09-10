package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Google_home_page {
    WebDriver driver;

    // 1. Identify elements using @FindBy
    @FindBy(name = "q")
    private WebElement serach_box;

    @FindBy(name="btnK")
    private WebElement serach_button;

    @FindBy(linkText = "About")
    private WebElement about_link;

    @FindBy(linkText = "Storet")
    private WebElement Store_link;

    @FindBy(linkText = "Gmail")
    private WebElement Gmail_link;


    @FindBy(linkText = "Images")
    private WebElement Images_link;

    @FindBy(linkText = "Business")
    private WebElement Business_link;

    @FindBy(linkText = " How Search works ")
    private WebElement  HowSearchworkslink;

    @FindBy(linkText = "Advertising")
    private WebElement Advertising_link;

    @FindBy(linkText = "//div[text()='India']")
    private WebElement India;

    // 2. Constructor to initialize elements
    public Google_home_page(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);  // Initialize elements
    }

    public void serach_item(String item) {
        serach_box .sendKeys(item);
    }

    public void clickserach_button() {
        serach_button.click();
    }
    public void clickonabout_link() {
        about_link.click();
    }
    public void clickonImages_link() {
        Images_link.click();
    }
    public void clickonGmail_link() {
        Gmail_link.click();
    }
    public void clickonBusiness_link() {
        Business_link.click();
    }
    public void clickonHowSearchworkslink() {
        HowSearchworkslink.click();
    }
    public void clickonAdvertising_link() {
        Advertising_link.click();
    }
    public void clickonIndia() {
        India.click();
    }


}
