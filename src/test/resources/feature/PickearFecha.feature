Feature: Automatización Datepicker JQuery

  Scenario: Reserva de una cita seleccionando una fecha en el calendario
    Given abro la página principal de JQuery Datepicker
    When cambio al iframe donde se encuentra el calendario
    And hago clic en el campo selección de fecha
    And selecciono el día 15 del mes actual
    Then valido que la fecha seleccionada aparece en el campo de texto

  Scenario: Selección de una fecha específica en un mes diferente
    Given abro la página principal de JQuery Datepicker
    When cambio al iframe donde se encuentra el calendario
    And hago clic en el campo selección de fecha
    And navego al próximo mes
    And selecciono el día 10 del próximo mes
    Then valido que la fecha seleccionada aparece en el campo de texto

  Scenario: Validación de campo bloqueado
    Given abro la página principal de JQuery Datepicker
    When intento ingresar una fecha manualmente en el campo de texto
    Then valido que no se permite la edición manual, solo desde el calendario
