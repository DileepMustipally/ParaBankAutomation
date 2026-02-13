package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTest extends BaseTest {

    @Test
    public void verifyLoginPage() {

        // 1️⃣ Locate Username field
        WebElement usernameField = driver.findElement(By.name("username"));
        Assert.assertTrue(usernameField.isDisplayed(), "Username field is not displayed");

        // 2️⃣ Locate Password field
        WebElement passwordField = driver.findElement(By.name("password"));
        Assert.assertTrue(passwordField.isDisplayed(), "Password field is not displayed");

        // 3️⃣ Enter credentials
        usernameField.sendKeys("john");
        passwordField.sendKeys("demo");

        // 4️⃣ Locate Login button
        WebElement loginButton = driver.findElement(By.xpath("//input[@value='Log In']"));
        Assert.assertTrue(loginButton.isDisplayed(), "Login button is not displayed");

        // 5️⃣ Click Login
        loginButton.click();

        // 6️⃣ Explicit wait for Accounts Overview heading
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[@id='showOverview']/h1")));

        // 7️⃣ Verify successful login
        WebElement overviewHeading = driver.findElement(By.xpath("//*[@id='showOverview']/h1"));
        Assert.assertEquals(overviewHeading.getText(), "Accounts Overview");


        //Open New Account

        WebElement openNewAccount = driver.findElement(By.linkText("Open New Account"));
        Assert.assertTrue(openNewAccount.isDisplayed(), "open new account is not displayed");
        openNewAccount.click();

        //Explicit wait for Open New Account

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("title")));

        Assert.assertTrue(driver.getPageSource().contains("Open New Account"),
                "Open new account login failed - Open New Account not found");

        WebElement accountTypeDropdown = driver.findElement(By.id("type"));
        Select accountType = new Select(accountTypeDropdown);
        accountType.selectByVisibleText("SAVINGS");

        //Open New Account Button

        WebElement openNewAccountButton = driver.findElement(By.className("button"));
        openNewAccountButton.click();
        System.out.println("URL after click: " + driver.getCurrentUrl());



        // Validation for Account Opened
        WebElement accountOpenedText = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//h1[text()='Account Opened!']")
                )
        );

        Assert.assertTrue(accountOpenedText.isDisplayed(),
                "Account Opened page is not displayed");


        //Account number Validation
        WebElement newAccountNumber = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("newAccountId")));
        String accountNumber = newAccountNumber.getText();
        System.out.println("New Account Number is: + accountNumber");



    }
}




