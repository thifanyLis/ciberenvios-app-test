@anulacion
Feature: Anulación de envíos

  Background:
    Given que Ana ingresó a CiberEnvíos

  Scenario: Anulación exitosa de un envío registrado
    When registra un envío con los siguientes datos
      | destino      | Arequipa          |
      | peso         | 1.5               |
      | servicio     | Estándar          |
      | destinatario | Lucía Ramos       |
      | dni          | 48273915          |
      | celular      | 956124738         |
      | entrega      | Recojo en agencia |
      | direccion    |                   |
      | cupon        |                   |
      | pago         | Yape              |
    And rastrea el envío con el código recibido
    Then el envío debería estar "Registrado"
    When confirma la anulación del envío
    Then el envío debería estar "Anulado"

  Scenario Outline: Envíos que no se pueden anular
    When rastrea el envío "<codigo>" desde Inicio
    Then el envío debería estar "<estado>"
    When intenta anular el envío
    Then debería ver el mensaje de anulación "<mensaje>"
    And el envío debería estar "<estado>"

    Examples:
      | codigo     | estado    | mensaje                                  |
      | ENV-204518 | En camino | Solo se puede anular un envío registrado |
      | ENV-198342 | Entregado | Solo se puede anular un envío registrado |
      | ENV-201877 | Anulado   | El envío ya está anulado                 |
