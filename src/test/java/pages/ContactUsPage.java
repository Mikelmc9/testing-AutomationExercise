package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ContactUsPage extends BasePage {

    private By contactUsLink = By.xpath("//a[@href='/contact_us']");
    private By nameInput = By.xpath("//input[@data-qa='name']");
    private By emailInput = By.xpath("//input[@data-qa='email']");
    private By subjectInput = By.xpath("//input[@data-qa='subject']");
    private By messageInput = By.xpath("//textarea[@data-qa='message']");
    private By submitButton = By.xpath("//input[@data-qa='submit-button']");
    private By successMessage = By.xpath("//div[@class='status alert alert-success']");

    public ContactUsPage(WebDriver driver) {
        super(driver);
    }

    public void goToContactUs() {
        click(contactUsLink);
    }

    public void fillAndSubmitContactForm(String name, String email, String subject, String message) {
        type(nameInput, name);
        type(emailInput, email);
        type(subjectInput, subject);
        type(messageInput, message);
        jsClick(submitButton);
        
        // Aceptar la alerta nativa de JavaScript del navegador
        driver.switchTo().alert().accept();
    }

    public String getSuccessMessage() {
        return getText(successMessage);
    }
}
