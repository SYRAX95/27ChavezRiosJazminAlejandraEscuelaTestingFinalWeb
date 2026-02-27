package page;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.core.annotations.findby.FindBy;

@DefaultUrl("https://www.saucedemo.com/")
public class sauceJPage extends PageObject {

    // LOGIN
    @FindBy(id = "user-name")
    WebElementFacade username;

    @FindBy(id = "password")
    WebElementFacade password;

    @FindBy(id = "login-button")
    WebElementFacade loginButton;

    @FindBy(css = ".app_logo")
    WebElementFacade lblLogo;

    // INVENTORY
    @FindBy(id = "add-to-cart-sauce-labs-backpack")
    WebElementFacade btnAddBackpack;

    @FindBy(className = "shopping_cart_link")
    WebElementFacade btnCart;

    @FindBy(className = "inventory_item_name")
    WebElementFacade lblProductName;

    // CHECKOUT
    @FindBy(id = "checkout")
    WebElementFacade btnCheckout;

    @FindBy(id = "first-name")
    WebElementFacade inputFirstName;

    @FindBy(id = "last-name")
    WebElementFacade inputLastName;

    @FindBy(id = "postal-code")
    WebElementFacade inputPostalCode;

    @FindBy(id = "continue")
    WebElementFacade btnContinue;

    @FindBy(id = "finish")
    WebElementFacade btnFinish;

    @FindBy(className = "complete-header")
    WebElementFacade lblConfirmation;

    // =========================
    // MÉTODOS
    // =========================

    public void enterUsername(String user) {
        username.type(user);
    }

    public void enterPassword(String pass) {
        password.type(pass);
    }

    public void clickLogin() {
        loginButton.click();
    }

    public void validarLoginExitoso(String tituloEsperado) {
        lblLogo.shouldContainText(tituloEsperado);
    }

    public void agregarBackpackAlCarrito() {
        btnAddBackpack.click();
    }

    public void entrarAlCarrito() {
        btnCart.waitUntilClickable().click();
    }

    public void validarProductoEnCarrito(String nombreProducto) {
        lblProductName.shouldContainText(nombreProducto);
    }

    public void accederAlCheckout() {
        btnCheckout.waitUntilClickable().click();
    }

    public void esperarFormularioCheckout() {
        inputFirstName.waitUntilVisible();
    }
    public void completarFormulario(String nombre, String apellido, String codigoPostal) {
        esperarFormularioCheckout();
        inputFirstName.type(nombre);
        inputLastName.type(apellido);
        inputPostalCode.type(codigoPostal);
        btnContinue.click();
    }

    public void confirmarCompra() {
        btnFinish.click();
    }

    public void validarMensajeFinal(String mensajeEsperado) {
        lblConfirmation.shouldContainText(mensajeEsperado);
    }

    @FindBy(id = "cancel")
    WebElementFacade btnCancel;

    public void cancelarCompra() {
        btnCancel.waitUntilClickable().click();
    }

}