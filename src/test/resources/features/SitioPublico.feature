Feature: Prueba de Humo de la App Mi Movistar
  As a user of the Mi Movistar app
  I want to verify that the basic navigation functions are working correctly
  To ensure the minimum quality of the application.

  Scenario: Validation of Inicio de Sesion button
    Given que estoy en la aplicación Mi Movistar
    And el usuario hace clic en el botón de inicio de sesión
    Then se mostrará la página de inicio de sesión

  Scenario: Validation of redirection to Movistar Prepaid Packages
    When selecciono el elemento Paquetes Prepago
    Then debería ser redirigido a "prepago.movistar.co/paquetes?type=directo&offerCode=7305&utm_source=app&utm_medium=banner&utm_campaign=app_banner_sitio_publico_paq18&canal=app_banner_sitio_publico_paq18"

  Scenario: Validation of Registra tu IMEI element
    When selecciono el elemento Registra tu IMEI
    Then debería ser redirigido a "atencionalcliente.movistar.co/Proteccion_al_usuario/No_al_hurto_de_terminales/?utm_source=App&utm_medium=Boton_Menu+&utm_campaign=Registro_Emei&utm_term=Pospago_Prepago"

  Scenario: Validation of redirection to Nueva SIM
    When selecciono el elemento Nueva SIM
    Then debería ser redirigido a "prepago.movistar.co/portabilidad-prepago?utm_source=app&utm_medium=mis_productos_ln_prepago&utm_campaign=app_mis_productos_ln_prepago&canal=app_mis_productos_ln_prepago"

  Scenario: Validation of Ayuda element
    When selecciono el elemento Ayuda
    Then se debería mostrar la pantalla de Ayuda

  Scenario: Validacion de la opcion Bienvenido a la App Mi Movistar
    When selecciono la opcion Bienvenido App Mi Movistar
    Then se redirigira al video de youtube con descripcion "Gestiona tus servicios Pospago, Prepago y Hogar desde la App Mi Movistar"

  Scenario: Validation of Portability element
    When selecciono el elemento Portabilidad
    Then se debería mostrar la pantalla de Portabilidad

  Scenario: Validacion de Consulta el estado de tu portabilidad item
    When selecciono la opción Consulta el estado de tu portabilidad
    Then debería ser redirigido a "www.portabilidadcolombia.com.co/"

  Scenario: Validacion de Haz seguimiento de la llegada de tu SIM item
    When selecciono la opción Haz seguimiento de la llegada de tu SIM
    Then debería ser redirigido a "e2e.movistar.com.co/TRACKINGWEB/search"

  Scenario: Validacion de Pasa tu línea móvil a Movistar item
    When selecciono la opción Pasa tu línea móvil a Movistar
    Then debería ser redirigido a "www.movistar.com.co/portabilidad-movil?utm_source=app&utm_medium=sitio_publico&utm_campaign=app_sitio_publico_portabilidadposypre&canal=app_sitio_publico_portabilidadposypre"

  Scenario: Validation of Recarga tu paquete element
    When selecciono el elemento Recarga tu paquete
    Then se debería mostrar la pantalla de Recarga tu paquete


  Scenario: Validacion Slide ver plan
    When selecciono el slide ver plan
    Then se mostrará la página de inicio de sesión

  Scenario: Validacion Slide Conocer privilegios
    When selecciono el slide conocer privilegios
    Then debería ser redirigido a "https://descubre.movistar.co/formularios/captacion-datos-fibra-app/?utm_source=App&utm_medium=Popup_App_NBA&utm_campaign=Form_NBA_App_Fibra&utm_term=Fibra_NBA"

  Scenario: Validacion Slide Datos3x1
    When selecciono el slide Datos3x1
    Then se debería mostrar la pantalla de Recarga tu paquete


  Scenario: Validation of Términos y condiciones element
    When selecciono el elemento Términos y condiciones
    Then se debería mostrar la pantalla de Términos y condiciones

  Scenario: Validation of Agendar cita en Centro de Experiencia element
    When selecciono el elemento Agendar cita en Centro de Experiencia
    Then se debería mostrar la tarjeta de Agendar cita en Centro de Experiencia

  Scenario: Validation of Rastrea tu instalación element
    When selecciono el elemento Rastrea tu instalación
    Then se debería mostrar la pantalla de Rastrea tu instalacion

  Scenario: Validacion del elemento de Guia bot
    When selecciono el elemento Guia bot
    Then debería ser redirigido a "https://api.whatsapp.com/send?phone=573152333333&text=hola&source=&data="

  Scenario: Validacion del elemento Paga tu factura
    When selecciono el elemento Paga tu factura
    Then debería ser redirigido a "https://movistar.recaudo.epayco.co/"