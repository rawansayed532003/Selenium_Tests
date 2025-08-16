package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class addUser {

    private WebDriver driver;

   //Add user

    @FindBy(xpath = "//span[text()='Admin']")
    private WebElement adminOption;

    @FindBy(xpath = "//button[@type='button' and contains(@class, 'oxd-button--secondary')]")
    private WebElement addButton;

    @FindBy(xpath = "//label[text()='User Role']/following::div[contains(@class, 'oxd-select-text-input') and text()='-- Select --']")
    private WebElement userRoleDropdown;

    @FindBy(xpath = "//label[text()='Status']/following::div[contains(@class,'oxd-select-text')][1]")
    private WebElement statusDropdown;

    @FindBy(xpath = "//label[text()='Employee Name']/following::input[@placeholder='Type for hints...']")
    private WebElement employeeNameField;

    @FindBy(xpath = "//label[text()='Username']/following::input[@class='oxd-input oxd-input--active' and @autocomplete='off']")
    private WebElement usernameField;

    @FindBy(xpath = "//label[text()='Password']/following::input[@type='password' and @autocomplete='off'][1]")
    private WebElement passwordField;

    @FindBy(xpath = "//label[text()='Confirm Password']/following::input[@type='password' and @autocomplete='off'][1]")
    private WebElement confirmPasswordField;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement saveButton;

    @FindBy(xpath = "//span[contains(@class, 'oxd-input-field-error-message') and text()='Should be at least 5 characters']")
    private WebElement errorMessage;

    // search

    @FindBy(xpath = "//label[text()='Username']/following::input[1]")
    private WebElement searchUsernameField;

    @FindBy(xpath = "//label[text()='User Role']/following::div[contains(@class,'oxd-select-text')]")
    private WebElement searchUserRoleDropdown;

    @FindBy(xpath = "//label[text()='Employee Name']/following::input[1]")
    private WebElement searchEmployeeNameField;

    @FindBy(xpath = "//label[text()='Status']/following::div[contains(@class,'oxd-select-text')]")
    private WebElement searchStatusDropdown;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement searchButton;

    @FindBy(xpath = "//button[@type='button' and text()='Reset']")
    private WebElement resetButton;

    // ================= Delete Section =================

    @FindBy(xpath = "//button[@class='oxd-icon-button oxd-table-cell-action-space' and @type='button']")
    private WebElement deleteIcon;

    @FindBy(xpath = "//button[normalize-space()='Yes, Delete']")
    private WebElement confirmDeleteButton;


    public addUser(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    private WebElement waitForElementToBeClickable(WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    private WebElement waitForElementToBeVisible(By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public void clickAdminOption() {
        waitForElementToBeClickable(adminOption).click();
    }

    public void clickAddButton() {
        waitForElementToBeClickable(addButton).click();
    }

    public void selectUserRole(String role) {
        waitForElementToBeClickable(userRoleDropdown).click();
        WebElement roleOption = waitForElementToBeVisible(
                By.xpath(".//div[@role='option' and contains(.,'" + role + "')]")
        );
        roleOption.click();
    }

    public void selectStatus(String status) {
        waitForElementToBeClickable(statusDropdown).click();
        WebElement optionToSelect = waitForElementToBeVisible(
                By.xpath("//div[@role='option' and span[text()='" + status + "']]")
        );
        optionToSelect.click();
    }

    public void enterEmployeeName(String employeeName) {
        employeeNameField.sendKeys(employeeName);
        WebElement suggestion = waitForElementToBeVisible(
                By.xpath("//div[@role='option' and contains(.,'" + employeeName + "')]")
        );
        suggestion.click();
    }

    public void enterUsername(String username) {
        waitForElementToBeClickable(usernameField).sendKeys(username);
    }

    public void enterPassword(String password) {
        waitForElementToBeClickable(passwordField).sendKeys(password);
    }

    public void enterConfirmPassword(String confirmPassword) {
        waitForElementToBeClickable(confirmPasswordField).sendKeys(confirmPassword);
    }

    public void clickSave() {
        waitForElementToBeClickable(saveButton).click();
    }

    public boolean isErrorMessageDisplayed() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOf(errorMessage));
            return errorMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void searchByUsername(String username) {
        waitForElementToBeClickable(searchUsernameField).clear();
        searchUsernameField.sendKeys(username);
        waitForElementToBeClickable(searchButton).click();
    }

    public void searchByUserRole(String role) {
        waitForElementToBeClickable(searchUserRoleDropdown).click();
        WebElement roleOption = waitForElementToBeVisible(
                By.xpath("//div[@role='option' and text()='" + role + "']")
        );
        roleOption.click();
        waitForElementToBeClickable(searchButton).click();
    }

    public void searchByEmployeeName(String empName) {
        searchEmployeeNameField.sendKeys(empName);
        WebElement suggestion = waitForElementToBeVisible(
                By.xpath("//div[@role='option' and contains(.,'" + empName + "')]")
        );
        suggestion.click();
        waitForElementToBeClickable(searchButton).click();
    }

    public void searchByStatus(String status) {
        waitForElementToBeClickable(searchStatusDropdown).click();
        WebElement statusOption = waitForElementToBeVisible(
                By.xpath("//div[@role='option' and text()='" + status + "']")
        );
        statusOption.click();
        waitForElementToBeClickable(searchButton).click();
    }

    public void resetSearch() {
        waitForElementToBeClickable(resetButton).click();
    }

    public void deleteUser(String username) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement userRow = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[@class='oxd-table-card']//div[contains(text(),'" + username + "')]")
        ));

        WebElement deleteIcon = userRow.findElement(
                By.xpath(".//button[contains(@class,'oxd-icon-button') and .//i[contains(@class,'bi-trash')]]")
        );
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", deleteIcon);


        WebElement confirmDeleteBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(.,'Yes, Delete')]")
        ));
        confirmDeleteBtn.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'Successfully Deleted')]")
        ));
    }}









