package steps;

import net.serenitybdd.annotations.Step;
import page.sauceJPage;

public class sauceJSteps {

    sauceJPage page;

    // LOGIN

    @Step("Abrir página SauceDemo")
    public void abrirSauceDemo() {
        page.open();
    }

    @Step("Escribir usuario")
    public void escribirUsuario(String usuario) {
        page.enterUsername(usuario);
    }

    @Step("Escribir contraseña")
    public void escribirPassword(String password) {
        page.enterPassword(password);
    }

    @Step("Click login")
    public void clickLogin() {
        page.clickLogin();
    }

    @Step("Validar login exitoso")
    public void validarLogin(String titulo) {
        page.validarLoginExitoso(titulo);
    }

    // COMPRA

    @Step("Agregar backpack al carrito")
    public void agregarBackpack() {
        page.agregarBackpackAlCarrito();
    }

    @Step("Entrar al carrito")
    public void entrarCarrito() {
        page.entrarAlCarrito();
    }

    @Step("Validar producto en carrito")
    public void validarProductoCarrito(String nombreProducto) {
        page.validarProductoEnCarrito(nombreProducto);
    }

    @Step("Acceder al checkout")
    public void accederCheckout() {
        page.accederAlCheckout();
    }

    @Step("Completar formulario")
    public void completarFormulario(String nombre, String apellido, String codigo) {
        page.completarFormulario(nombre, apellido, codigo);
    }

    @Step("Confirmar compra")
    public void confirmarCompra() {
        page.confirmarCompra();
    }

    @Step("Validar mensaje final")
    public void validarMensajeFinal(String mensaje) {
        page.validarMensajeFinal(mensaje);
    }
}