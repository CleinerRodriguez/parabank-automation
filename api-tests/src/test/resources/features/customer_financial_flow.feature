Feature: Flujo de Gestión de Cuentas y Transferencias Bancarias

  Background:
    # Definimos la URL base y cargamos el archivo de datos
    * url 'https://parabank.parasoft.com/parabank'
    * def testData = read('classpath:data/data.json')
    * configure headers = { 'Accept': 'application/json' }

  Scenario: Ejecución de flujo de negocio completo para nuevo producto financiero

    # 1. LOGIN: Autenticación inicial del cliente
    Given path 'login.htm'
    And params { username: '#(testData.username)', password: '#(testData.password)' }
    When method post
    Then status 200

    # 2. CREAR CUENTA: Apertura de cuenta de ahorros (savings)
    Given path 'services_proxy/bank/createAccount'
    And param customerId = testData.customerId
    And param newAccountType = testData.newAccountType
    And param fromAccountId = testData.fromAccountId
    When method post
    Then status 200
    And match response.type == 'SAVINGS'
    # Almacenamos el ID generado dinámicamente para los siguientes pasos
    * def createdAccountId = response.id

    # 3. CONSULTAR CUENTA: Validación de asociación y saldo
    Given path 'services_proxy/bank/accounts', createdAccountId
    When method get
    Then status 200
    And match response.id == createdAccountId
    And match response.balance == '#number'
    And assert response.balance >= 0

    # 4. TRANSFERENCIA: Movimiento de fondos a la nueva cuenta
    Given path 'services_proxy/bank/transfer'
    And params { fromAccountId: '#(testData.fromAccountId)', toAccountId: '#(createdAccountId)', amount: '#(testData.amount)' }
    When method post
    Then status 200
    And match response contains 'Successfully transferred'

    # 5. HISTORIAL: Verificación de la transacción
    Given path 'services_proxy/bank/accounts', createdAccountId, 'transactions'
    When method get
    Then status 200
    And match response != []
    And match response[0].amount == testData.amount
    And match response[0].type == '#string'
    And match response[0].date == '#notnull'
    And match response[0].accountId == createdAccountId