package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Collections;

public class suplogin {
    public static void main(String[] args) throws IOException {
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("prefs", Collections.singletonMap("credentials_enable_service", false));
        options.addArguments("--disable-blink-features=AutomationControlled");

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        String targetUrl = "https://tai.thetapacademy.com/login";
        String buttonXpath = "//button[contains(., 'Continue') or contains(., 'Login') or contains(., 'Sign')]";

        try {
            System.out.println("TC_01: Testing Valid Tap Academy Login...");
            driver.get(targetUrl);
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(., 'Email')]"))).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("email"))).sendKeys("lavanyasree.ch@gmail.com");
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath(buttonXpath))).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password"))).sendKeys("Learn@java");
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath(buttonXpath))).click();

            Thread.sleep(8000);
            takeScreenshot(driver, "TapAcademy_01_Success");
            System.out.println("Test 1: Successful.");

            driver.manage().deleteAllCookies();


            System.out.println("\nTC_02: Testing Wrong Credentials...");
            driver.get(targetUrl);
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(., 'Email')]"))).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("email"))).sendKeys("wronguser@gmail.com");
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath(buttonXpath))).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password"))).sendKeys("WrongPass123");
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath(buttonXpath))).click();

            Thread.sleep(8000);
            takeScreenshot(driver, "TapAcademy_02_Invalid");
            System.out.println("Test 2: Successful.");

            driver.manage().deleteAllCookies();


            System.out.println("\nTC_03: Testing Blank Fields...");
            driver.get(targetUrl);


            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(., 'Email')]"))).click();


            System.out.println("Attempting to click Continue with empty email field...");
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath(buttonXpath))).click();

            Thread.sleep(8000);
            takeScreenshot(driver, "TapAcademy_03_Blank_Attempt");
            System.out.println("Test 3: Successful.");

        } catch (Exception e) {
            System.out.println("Error found: " + e.getMessage());
            takeScreenshot(driver, "System_Error_Report");
        } finally {
            System.out.println("\nClosing browser.");
            driver.quit();
        }
    }
    public static void takeScreenshot(WebDriver driver, String fileName) throws IOException {
        File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File destFile = new File("Screenshots/" + fileName + ".png");
        FileUtils.copyFile(source, destFile);
        System.out.println("Screenshot saved: " + destFile.getAbsolutePath());
    }
}