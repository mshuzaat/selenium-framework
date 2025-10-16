package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
	
	private WebDriver driver;
	private WebDriverWait wait;
	
	private By usernameTextBox = By.name("username");
	private By passwordTextBox = By.name("password");
	private By loginButton = By.xpath("//button[contains(@class,'orangehrm-login-button')]");

	public LoginPage(WebDriver driver)
	{
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(40));
	}
	
	public void enterUsername(String username)
	{
		wait.until(ExpectedConditions.invisibilityOfElementLocated(usernameTextBox));
		driver.findElement(usernameTextBox).clear();
		driver.findElement(usernameTextBox).sendKeys(username);
	}
	
	public void enterPassword(String password)
	{
		wait.until(ExpectedConditions.invisibilityOfElementLocated(passwordTextBox));
		driver.findElement(passwordTextBox).clear();
		driver.findElement(passwordTextBox).sendKeys(password);
	}

	public void clickLogin()
	{
		driver.findElement(loginButton).click();
	}
}
