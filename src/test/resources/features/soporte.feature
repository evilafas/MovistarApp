Feature: Opcion soporte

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
