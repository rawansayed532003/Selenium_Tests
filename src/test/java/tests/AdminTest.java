package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;
import Pages.addUser;
import Pages.login;

import java.time.Duration;
import java.util.List;

public class AdminTest {

    private WebDriver driver;
    private WebDriverWait wait;
    private login login;
    private addUser addUser;
    private String newUsername = "Test 2";

    @BeforeClass
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // init once
    }

    @Test
    public void testAddAndSearchUser() {
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        login = new login(driver);
        login.login("Admin", "admin123");

        addUser = new addUser(driver);
        addUser.clickAdminOption();

        addUser.clickAddButton();

        addUser.selectUserRole("ESS");
        addUser.selectStatus("Enabled");
        addUser.enterEmployeeName("Test  1");
        addUser.enterUsername(newUsername);
        addUser.enterPassword("Pass@123");
        addUser.enterConfirmPassword("Pass@123");

        addUser.clickSave();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[@class='oxd-table-card']//div[contains(text(),'" + newUsername + "')]")
        ));

        addUser.searchByUsername(newUsername);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement userRow = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[@class='oxd-table-card']//div[contains(text(),'" + newUsername + "')]")
        ));

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", userRow);


        WebElement deleteIcon = userRow.findElement(
                By.xpath("//button[contains(@class,'oxd-icon-button') and .//i[contains(@class,'bi-trash')]]"));

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", deleteIcon);

        WebElement confirmDeleteBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space()='Yes, Delete']")));
        confirmDeleteBtn.click();

        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.xpath("//div[@class='oxd-table-card']//div[contains(text(),'" + newUsername + "')]")
        ));


}
        @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
