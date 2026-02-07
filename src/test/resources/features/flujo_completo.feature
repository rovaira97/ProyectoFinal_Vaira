Feature: Flujo completo en OrangeHRM

  Scenario: Login exitoso
    Given el usuario navega a la pagina de login
    When el usuario ingresa credenciales validas
    Then el usuario deberia ver el dashboard

  Scenario: Buscar empleado
    Given el usuario esta logueado en la aplicacion
    And navega al modulo PIM
    When busca un empleado por nombre
    Then deberia ver resultados de la busqueda

  Scenario: Flujo completo E2E
    Given el usuario navega a la pagina de login
    When el usuario ingresa credenciales validas
    And navega al modulo PIM
    And busca un empleado por nombre
    Then el usuario cierra sesion correctamente
