@ProviderLegacy
Feature: Provider Legacy
  I want to use this template for my feature file

  Scenario: 1 Provider Legacy with Mandatory Fields TC-99289  
    Given I read testdata for the test case "TC666"
    Given I setup basepath for "Provider Legacy - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Legacy API"
    Then I verify the Status Code of the API against "200"
    

  Scenario: 2 Provider Legacy with MandatoryFields and taxId TC-99298
    Given I read testdata for the test case "TC667"
    Given I setup basepath for "Provider Legacy - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Legacy API"
    Then I verify the Status Code of the API against "200"
    
