package stepdefinitions;

import io.cucumber.java.es.*;
import net.serenitybdd.annotations.Steps;
import steps.sauceJSteps;

public class sauceJStepDefinitions {

    @Steps
    sauceJSteps steps;

    // LOGIN

    @Dado("que el usuario abre la página de SauceDemo")
    public void abrirPagina() {
        steps.abrirSauceDemo();
    }

    @Cuando("escribo el usuario {string}")
    public void escribirUsuario(String usuario) {
        steps.escribirUsuario(usuario);
    }

    @Y("escribo la contraseña {string}")
    public void escribirPassword(String password) {
        steps.escribirPassword(password);
    }

    @Y("hago clic en el boton Login")
    public void clickLogin() {
        steps.clickLogin();
    }

    @Entonces("el logeo fue exitoso en la pagina de SauceDemo con el titulo {string}")
    public void validarLogin(String titulo) {
        steps.validarLogin(titulo);
    }

    // COMPRA

    @Cuando("agrega el producto Sauce Labs Backpack al carrito")
    public void agregarProducto() {
        steps.agregarBackpack();
    }

    @Y("entrar al carrito")
    public void entrarCarrito() {
        steps.entrarCarrito();
    }

    @Entonces("debería ver el producto en el carrito")
    public void validarProducto() {
        steps.validarProductoCarrito("Sauce Labs Backpack");
    }

    @Cuando("accede al checkout")
    public void accederCheckout() {
        steps.accederCheckout();
    }

    @Y("completa el formulario con nombre {string}, apellido {string} y código postal {string}")
    public void completarFormulario(String nombre, String apellido, String codigo) {
        steps.completarFormulario(nombre, apellido, codigo);
    }

    @Y("confirma la compra")
    public void confirmarCompra() {
        steps.confirmarCompra();
    }

    @Entonces("debería visualizar el mensaje {string}")
    public void validarMensaje(String mensaje) {
        steps.validarMensajeFinal(mensaje);
    }


}