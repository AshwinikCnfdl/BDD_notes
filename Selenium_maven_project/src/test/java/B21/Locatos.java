package B21;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.List;

public class Locatos {
   static void sen1(){
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demowebshop.tricentis.com/");
        driver.findElement(By.linkText("Register")).click();
        driver.findElement(By.id("register-button")).click();
       List<WebElement> errors = driver.findElements(By.xpath("//span[@class='field-validation-error']"));
        for(WebElement error : errors){
            System.out.println(error.getAttribute("data-valmsg-for") + " error msg"+error.getText());
        }
    }
    static void sen2(){
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.facebook.com/");
           driver.findElement(By.id("email")).sendKeys("abc@gmail.com");
           driver.findElement(By.name("pass")).sendKeys("12345679");
           driver.findElement(By.name("login")).click();
           if(driver.getTitle().equals("Facebook")){
               System.out.println("testpass");
           }
           else{
               System.out.println("TestFaial");
               try {
                   WebElement error = driver.findElement(By.xpath("(//div[@class='clearfix _5466 _44mg'])[2]/div[2]"));
                   System.out.println(error.getText());
               }
               catch (Exception e){
                   System.out.println("not found error");
               }
           }
   }

    public static void main(String[] args) {
        sen2();
    }
}
