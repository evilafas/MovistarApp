Feature: mis cuentas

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
