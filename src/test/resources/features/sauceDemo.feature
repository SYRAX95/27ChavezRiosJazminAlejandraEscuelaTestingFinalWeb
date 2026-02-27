# language: es

@regression
Característica: Automatización del flujo de compra en SauceDemo

  Antecedentes:
    Dado que el usuario abre la página de SauceDemo
    Cuando escribo el usuario "standard_user"
    Y escribo la contraseña "secret_sauce"
    Y hago clic en el boton Login

  @SauseJ-1 @HappyPath
  Escenario: Verificar el logeo correcto
    Entonces el logeo fue exitoso en la pagina de SauceDemo con el titulo "Swag Labs"

  @SauseJ-2 @HappyPath
  Escenario: Compra exitosa
    Cuando agrega el producto Sauce Labs Backpack al carrito
    Y entrar al carrito
    Entonces debería ver el producto en el carrito
    Cuando accede al checkout
    Y completa el formulario con nombre "Karla", apellido "Palacios" y código postal "13001"
    Y confirma la compra
    Entonces debería visualizar el mensaje "Thank you for your order!"

  @SauseJ-4 @UnhappyPath
  Escenario: Intentar iniciar sesión con usuario bloqueado
    Dado que el usuario abre la página de SauceDemo
    Cuando escribo el usuario "locked_out_user"
    Y escribo la contraseña "secret_sauce"
    Y hago clic en el boton Login
    Entonces debería visualizar el mensaje de error "Epic sadface: Sorry, this user has been locked out."