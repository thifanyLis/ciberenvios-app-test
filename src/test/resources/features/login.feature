@login
Feature: Inicio de sesión en CiberEnvíos

  Background:
    Given que Ana abre CiberEnvíos

  Scenario: Ingreso exitoso
    When inicia sesión con usuario "ana" y contraseña "Cibertec123"
    Then debería ver el saludo "Hola, Ana Flores"

  Scenario Outline: Validaciones del inicio de sesión
    When inicia sesión con usuario "<usuario>" y contraseña "<clave>"
    Then debería ver el mensaje de login "<mensaje>" en "<campo>"
    And debería permanecer en la pantalla de inicio de sesión

    Examples:
      | usuario | clave       | campo   | mensaje                      |
      |         | Cibertec123 | usuario | El usuario es obligatorio    |
      | ana     |             | clave   | La contraseña es obligatoria |
      | ana     | Incorrecta  | login   | Credenciales inválidas       |
