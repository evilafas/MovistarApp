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

  Scenario: Validacion de la opcion Acceso a mis cuentas
    When selecciono la opcion Acceso a mis cuentas
    Then al seleccionar se deberan desplegar las siguientes opciones:
      | Opciones                                          | Titulo esperado                                   |
      | ¿Cómo puedo cerrar sesión?                        | ¿Cómo puedo cerrar sesión?                        |
      | Veo líneas que no reconozco                       | Veo líneas que no reconozco                       |
      | ¿Por qué no veo todos los productos con Movistar? | ¿Por qué no veo todos los productos con Movistar? |
      | ¿Si soy un cliente empresarial puedo ingresar?    | ¿Si soy un cliente empresarial puedo ingresar?    |
      | Ingresando un número celular                      | Ingresando un número celular                      |
      | Acceso por correo electrónico                     | Acceso por correo electrónico                     |

  Scenario: Validacion del menu de Soporte aplicacion Mi Movistar
    When selecciono la opcion Soporte Aplicacion Mi Movistar
    Then Se mostrará la pantalla de ¿Como te podemos ayudar?


  Scenario: Validacion de la opcion de soporte tecnico de Wifi, internet, television o linea fija.
    When Selecciono la opcion de Soporte tecnico de Wifi, Internet, televosion o linea fija.
    Then Se desplegaran las siguientes opciones:
      | Opciones                                             | Comportamiento Esperado                                                                                                                    |
      | Activar Netflix incluido en tu plan                  | se redirigira al video de youtube con descripcion "🍿 Si adquiriste un plan en Movistar con Netflix incluido"                              |
      | Conoce tu TV                                         | Se redirigira al enlace "movistar.com.co/television?utm_source=app&utm_medium=app&utm_campaign=sac_ayuda_conoce_tu_tv"                     |
      | Uso correcto del Repetidor para tu Fibra Óptica      | se redirigira al video de youtube con descripcion "Descubre en este vídeo cómo ampliar la cobertura de tu red con el Repetidor Smart WiFi" |
      | ¡5 tips para sacar el máximo provecho a tu red WiFi! | se redirigira al video de youtube con descripcion "🏠En este video entenderás el funcionamiento de tu red WiFi"                            |
      | Conoce más de Smart WiFi                             | se redirigira al video de youtube con descripcion "¡Hazlo Fácil! Aprende a sincronizar la App Smart WiFi"                                  |
      | Soy cliente con Internet Hogar                       | Se muestra la pantalla de "Soy cliente con Internet Hogar"                                                                                 |
      | Soy cliente Fibra Óptica                             | Se muestra la pantalla de "Soy cliente Fibra Óptica"                                                                                       |


  Scenario: Validacion de la opcion de Servicio al Cliente
    When Selecciono la opcion de Servicio al Cliente.
    Then Se desplegaran las siguientes opciones:
      | Opciones                        | Comportamiento Esperado                                      |
      | Peticion, queja o reclamo       | Se muestra la pantalla de "Peticion, queja o reclamo"        |
      | Atencion de servicio al cliente | Se muestra la pantalla de "Atencion de serivicio al cliente" |
      | Soluciones agiles               | Se muestra la pantalla de "Soluciones agiles"                |


  Scenario: Validacion de la opcion de Contrata productos y servicios.
    When Selecciono la opcion de Contrata productos y servicios.
    Then Se desplegaran las siguientes opciones:
      | Opciones                                    | Comportamiento Esperado                                                 |
      | Opcion 1: Quiero comprar un telefono        | se redirigira a la pantalla de "Quiero comprar un telefono"             |
      | Opcion 2: Quiero Fibra Optica en mi casa    | Se redirigira al enlace "http://movistarco-prod.telefonicawebsites.co/" |
      | Opcion 3: ¿Como puedo adquirir un producto? | Se redirigira a la pantalla de "¿Como puedo adquirir un producto?"      |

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