Feature: Applicable price query

  Background:
    * url 'http://localhost:' + karate.properties['karate.port'] + '/api/v1'

  Scenario: Test 1 - day 14 at 10:00, base tariff applies
    Given path 'prices'
    And param applicationDate = '2020-06-14T10:00:00'
    And param productId = 35455
    And param brandId = 1
    When method get
    Then status 200
    And match response contains { priceList: 1, price: 35.50 }

  Scenario: Test 2 - day 14 at 16:00, promo tariff wins by priority
    Given path 'prices'
    And param applicationDate = '2020-06-14T16:00:00'
    And param productId = 35455
    And param brandId = 1
    When method get
    Then status 200
    And match response contains { priceList: 2, price: 25.45 }

  Scenario: Test 3 - day 14 at 21:00, promo expired, base tariff again
    Given path 'prices'
    And param applicationDate = '2020-06-14T21:00:00'
    And param productId = 35455
    And param brandId = 1
    When method get
    Then status 200
    And match response contains { priceList: 1, price: 35.50 }

  Scenario: Test 4 - day 15 at 10:00, morning tariff
    Given path 'prices'
    And param applicationDate = '2020-06-15T10:00:00'
    And param productId = 35455
    And param brandId = 1
    When method get
    Then status 200
    And match response contains { priceList: 3, price: 30.50 }

  Scenario: Test 5 - day 16 at 21:00, evening tariff
    Given path 'prices'
    And param applicationDate = '2020-06-16T21:00:00'
    And param productId = 35455
    And param brandId = 1
    When method get
    Then status 200
    And match response contains { priceList: 4, price: 38.95 }

  Scenario: No applicable price returns 404
    Given path 'prices'
    And param applicationDate = '2019-01-01T00:00:00'
    And param productId = 35455
    And param brandId = 1
    When method get
    Then status 404
    And match response contains { status: 404 }

  Scenario: Missing parameter returns 400
    Given path 'prices'
    And param productId = 35455
    And param brandId = 1
    When method get
    Then status 400
    And match response contains { status: 400 }