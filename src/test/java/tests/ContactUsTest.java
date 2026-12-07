package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.ContactUsPage;

public class ContactUsTest extends BaseTest {

    @Test(description = "TC04 - Enviar formulario de contacto y validar alerta de confirmación")
    public void verifyContactUsFormSubmission() {
        ContactUsPage contactPage = new ContactUsPage(driver);

        contactPage.goToContactUs();
        contactPage.fillAndSubmitContactForm(
            "QA Tester", 
            "qa.portafolio@test.com", 
            "Consulta sobre envío", 
            "Este es un mensaje automatizado de prueba para validar el formulario de contacto."
        );

        Assert.assertEquals(contactPage.getSuccessMessage(), 
            "Success! Your details have been submitted successfully.",
            "El mensaje de éxito del formulario de contacto no coincide.");
    }
}
