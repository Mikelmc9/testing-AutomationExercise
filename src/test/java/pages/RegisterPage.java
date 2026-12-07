package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class RegisterPage extends BasePage {

    // Paso 1: Registro inicial
    private By signupLoginLink = By.xpath("//a[contains(text(),'Signup / Login')]");
    private By signupNameInput = By.xpath("//input[@data-qa='signup-name']");
    private By signupEmailInput = By.xpath("//input[@data-qa='signup-email']");
    private By signupButton = By.xpath("//button[@data-qa='signup-button']");

    // Paso 2: Formulario completo
    private By titleMrRadio = By.id("id_gender1");
    private By passwordInput = By.id("password");
    private By daysSelect = By.id("days");
    private By monthsSelect = By.id("months");
    private By yearsSelect = By.id("years");
    private By firstNameInput = By.id("first_name");
    private By lastNameInput = By.id("last_name");
    private By addressInput = By.id("address1");
    private By countrySelect = By.id("country");
    private By stateInput = By.id("state");
    private By cityInput = By.id("city");
    private By zipcodeInput = By.id("zipcode");
    private By mobileNumberInput = By.id("mobile_number");
    private By createAccountButton = By.xpath("//button[@data-qa='create-account']");

    // Verificación y limpieza
    private By accountCreatedTitle = By.xpath("//h2[@data-qa='account-created']");
    private By continueButton = By.xpath("//a[@data-qa='continue-button']");
    private By deleteAccountLink = By.xpath("//a[@href='/delete_account']");
    private By accountDeletedTitle = By.xpath("//h2[@data-qa='account-deleted']");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    public void startRegistration(String name, String email) {
        click(signupLoginLink);
        type(signupNameInput, name);
        type(signupEmailInput, email);
        click(signupButton);
    }

    public void completeAccountDetails(String password, String firstName, String lastName) {
        click(titleMrRadio);
        type(passwordInput, password);

        new Select(waitForVisibility(daysSelect)).selectByValue("15");
        new Select(waitForVisibility(monthsSelect)).selectByValue("6");
        new Select(waitForVisibility(yearsSelect)).selectByValue("1995");

        type(firstNameInput, firstName);
        type(lastNameInput, lastName);
        type(addressInput, "Av. Siempre Viva 742");
        new Select(waitForVisibility(countrySelect)).selectByVisibleText("Canada");
        type(stateInput, "Ontario");
        type(cityInput, "Toronto");
        type(zipcodeInput, "M5V 2H1");
        type(mobileNumberInput, "1234567890");

        jsClick(createAccountButton);
    }

    public String getAccountCreatedMessage() {
        return getText(accountCreatedTitle);
    }

    public void deleteAccount() {
        jsClick(continueButton);
        jsClick(deleteAccountLink);
    }

    public String getAccountDeletedMessage() {
        return getText(accountDeletedTitle);
    }
}
