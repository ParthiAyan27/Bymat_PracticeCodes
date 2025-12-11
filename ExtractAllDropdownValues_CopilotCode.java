package com.practice.select.dropdownfunctionality;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

public class ExtractAllDropdownValues_CopilotCode {

    public static void main(String[] args) throws InterruptedException {
        // ...existing code...

        WebDriver driver = null;
        String Browser = "Chrome"; // change to Edge/Firefox if needed

        if (Browser.equalsIgnoreCase("Chrome")) {
            driver = new ChromeDriver();
            System.out.println("Chrome browser is launched successfully");
            driver.manage().window().maximize();
        } else if (Browser.equalsIgnoreCase("Edge")) {
            driver = new EdgeDriver();
            driver.manage().window().maximize();
            System.out.println("Edge browser is launched successfully");
        } else {
            driver = new FirefoxDriver();
            driver.manage().window().maximize();
            Thread.sleep(3000);
            System.out.println("Firefox browser is launched successfully");
        }

        try {
            driver.get("https://demo.automationtesting.in/Register.html");
            Thread.sleep(3000);

            // list of select element ids on the registration page
            String[] selectIds = { "Skills", "countries", "yearbox", "monthbox", "daybox" };

            for (String id : selectIds) {
                try {
                    WebElement selectElem = driver.findElement(By.id(id));
                    String tag = selectElem.getTagName();
                    if (!"select".equalsIgnoreCase(tag)) {
                        System.out.println("Element with id='" + id + "' is not a <select> (tag=" + tag + "). Skipping.");
                        continue;
                    }

                    Select sel = new Select(selectElem);
                    List<WebElement> options = sel.getOptions();

                    System.out.println("\nDropdown (id='" + id + "') - total options: " + options.size());
                    for (int i = 0; i < options.size(); i++) {
                        WebElement opt = options.get(i);
                        String text = opt.getText().trim();
                        String value = opt.getAttribute("value");
                        System.out.println("  [" + i + "] text='" + text + "' value='" + value + "'");
                    }

                } catch (NoSuchElementException nse) {
                    System.out.println("Element with id='" + id + "' was not found on the page.");
                } catch (Exception e) {
                    System.out.println("Error while processing select with id='" + id + "': " + e.getMessage());
                }
            }

            // There is also a Select2 country widget on the page whose underlying select has
            // CSS class 'select2-hidden-accessible' and name 'country'. If you want to extract
            // its values, try locating by name 'country'.
            try {
                WebElement hiddenCountry = driver.findElement(By.name("country"));
                if (hiddenCountry != null && "select".equalsIgnoreCase(hiddenCountry.getTagName())) {
                    Select selCountry = new Select(hiddenCountry);
                    List<WebElement> opts = selCountry.getOptions();
                    System.out.println("\nSelect2 underlying dropdown (name='country') - total options: " + opts.size());
                    for (int i = 0; i < opts.size(); i++) {
                        System.out.println("  [" + i + "] text='" + opts.get(i).getText().trim() + "' value='" + opts.get(i).getAttribute("value") + "'");
                    }
                }
            } catch (NoSuchElementException ex) {
                // ignore if not present
            }

        } finally {
            Thread.sleep(2000);
            if (driver != null) {
                driver.quit();
            }
            System.out.println("Browser closed.");
        }

    }
}
