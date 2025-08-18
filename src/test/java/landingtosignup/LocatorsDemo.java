package landingtosignup;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class LocatorsDemo {

	// ✅ Move method outside main
	public static boolean isNotEmpty(String value) {
		return value != null && !value.trim().isEmpty();
	}
	// new code test test2
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		try {
			driver.get("https://www.wellteam.me");
			driver.manage().window().maximize();
			System.out.println("✅ Opened WellTeam");

			WebElement createaccount = wait.until(ExpectedConditions.elementToBeClickable(
					By.xpath("//a[contains(@href, '/auth/login') and contains(., 'Create account or login')]")));
			createaccount.click();
			System.out.println("✅ Clicked on 'Create account or login'");

			wait.until(ExpectedConditions.urlContains("/auth/login"));
			System.out.println("✅ Account Creation page is loaded");

			By createAccountLink = By.cssSelector("a[href='/auth/signup']");
			WebElement signupLink = wait.until(ExpectedConditions.presenceOfElementLocated(createAccountLink));

			try {
				wait.until(ExpectedConditions.elementToBeClickable(createAccountLink)).click();
				System.out.println("✅ Clicked on 'CREATE ACCOUNT'");
			} catch (Exception e) {
				System.out.println("⚠️ Normal click failed, use JS...");
				((JavascriptExecutor) driver).executeScript("arguments[0].click();", signupLink);
				System.out.println("✅ Clicked using JS fallback");
			}

			wait.until(ExpectedConditions.urlContains("/auth/signup"));
			System.out.println("✅ Signup page loaded: " + driver.getCurrentUrl());

			Thread.sleep(3000); // Wait for fields to load

			// Sample Data
			String firstName = "Test";
			String lastName = "User";
			String email = "AutoTest17@yopmail.com";
			String birthYear = "2000";
			String passwordVal = "12345678";
			String confirmPasswordVal = "12345678";

			// Validate First Name - must be non-empty and contain only letters
			if (isNotEmpty(firstName) && firstName.matches("^[a-zA-Z]+$")) {
				WebElement firstNameInput = wait
						.until(ExpectedConditions.visibilityOfElementLocated(By.name("first_name")));
				firstNameInput.clear(); // clear any default
				firstNameInput.sendKeys(firstName);
				System.out.println("✅ First name entered: " + firstName);
			} else {
				System.out.println("❌ Invalid First Name. Must contain only letters and not be empty.");
			}

			// Validate Last Name - must be non-empty and contain only letters
			if (isNotEmpty(lastName) && lastName.matches("^[a-zA-Z]+$")) {
				WebElement lastNameInput = wait
						.until(ExpectedConditions.visibilityOfElementLocated(By.name("last_name")));
				lastNameInput.clear();
				lastNameInput.sendKeys(lastName);
				System.out.println("✅ Last name entered: " + lastName);
			} else {
				System.out.println("❌ Invalid Last Name. Must contain only letters and not be empty.");
			}

			// Validate Email
			if (isNotEmpty(email)) {
				WebElement emailInput = driver.findElement(By.name("email"));
				emailInput.sendKeys(email);
			} else {
				System.out.println("❌ Email cannot be empty");
			}

			// Validate Birth Year
			if (isNotEmpty(birthYear) && birthYear.matches("^\\d{4}$")) {
				int year = Integer.parseInt(birthYear);
				if (year >= 1875) {
					WebElement birthYearInput = driver.findElement(By.name("birth_year"));
					birthYearInput.clear();
					birthYearInput.sendKeys(birthYear);
					System.out.println("✅ Birth year entered: " + birthYear);
				} else {
					System.out.println("❌ Invalid birth year. Year must be 1875 or later.");
				}
			} else {
				System.out.println("❌ Birth year must be a 4-digit number and cannot be empty.");
			}

			// Validate Password
			if (isNotEmpty(passwordVal) && isNotEmpty(confirmPasswordVal)) {
				WebElement passwordInput = driver.findElement(By.name("password"));
				passwordInput.sendKeys(passwordVal);

				WebElement confirmPasswordInput = driver.findElement(By.name("confirm_password"));
				confirmPasswordInput.sendKeys(confirmPasswordVal);

				String password = passwordInput.getDomAttribute("value");
				String confirmPassword = confirmPasswordInput.getDomAttribute("value");

				if (password.equals(confirmPassword)) {
					System.out.println("✅ Passwords match!");
				} else {
					System.out.println("❌ Passwords do not match.");
				}
			} else {
				System.out.println("❌ Password and Confirm password cannot be empty");
			}

			// Phone Number
			WebElement phoneInput = wait.until(
					ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='+123456789']")));
			phoneInput.clear();
			phoneInput.sendKeys("01732824776");

			// Check the Terms & Conditions
			WebElement termsCheckbox = driver.findElement(By.name("terms_condition"));
			if (!termsCheckbox.isSelected()) {
				((JavascriptExecutor) driver).executeScript("arguments[0].click();", termsCheckbox);
				System.out.println("✅ 'Terms & Conditions' checkbox checked.");
			}

			// Submit the form
			WebElement createAccountBtn = wait.until(
					ExpectedConditions.elementToBeClickable(By.xpath("//button[.//span[text()='Create Account']]")));
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", createAccountBtn);
			System.out.println("✅ Clicked 'Create Account' button");

			// open the mail server
			driver.get("https://yopmail.com/");
			driver.manage().window().maximize();
			System.out.println("✅ Opened Mail server");

			WebElement mailInput = wait
					.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='login']")));
			mailInput.clear(); // clear any default text
			mailInput.sendKeys(email);

			WebElement mailsubmit = wait
					.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"refreshbut\"]/button/i")));
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", mailsubmit);

			// Step 1: Switch to iframe that contains the email body
			driver.switchTo().frame("ifmail");
			// Step 2: Wait for and click the "UNLOCK WELLTEAM" link
			wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("a")));
			List<WebElement> links = driver.findElements(By.tagName("a"));
			links.get(0).click(); // Clicks the link
			System.out.println("✅ Clicked on 'UNLOCK WELLTEAM' button");

			// Optional: Switch back to default content if needed
			driver.switchTo().defaultContent();

			// Enter login password
			WebElement loginPasswordInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
					"//input[@type='password' and @name='password' and @placeholder='8+ characters required']")));
			loginPasswordInput.click();
			loginPasswordInput.sendKeys("12345678");

			// Submit login
			WebElement loginBtn = wait
					.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(., 'Login')]")));
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", loginBtn);
			System.out.println("✅ Clicked 'login' button");

		} catch (Exception e) {
			System.out.println("⚠️ Error occurred:");
			e.printStackTrace();
		} finally {
			driver.quit(); // Close the browser
			System.out.println("✅ Test finished. Browser closed.");
		}
	}
}
