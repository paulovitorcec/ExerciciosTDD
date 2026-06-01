Feature: Reserva de carro

  Scenario: Reserva dentro da área de cobertura

    Given que o passageiro está em "Belo Horizonte"
    When solicitar uma reserva
    Then deve retornar "Motorista a caminho"

  Scenario: Reserva fora da área de cobertura

    Given que o passageiro está em "Betim"
    When solicitar uma reserva
    Then deve retornar "Área fora de cobertura"