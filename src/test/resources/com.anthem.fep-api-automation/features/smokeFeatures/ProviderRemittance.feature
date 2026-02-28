@ProviderRemittance
Feature: Provider Remittance
  I want to use this template for my feature file

  Scenario: 1 Provider Remittance API for Positive Scenario TC-99270
    Given I read testdata for the test case "TC685"
    Given I setup basepath for "Provider Remittance - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Remittance API"
    Then I verify the Status Code of the API against "200"
    

  Scenario: 2 Provider Remittance API for Positive Scenario TC-99270
    Given I read testdata for the test case "TC686"
    Given I setup basepath for "Provider Remittance - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Remittance API"
    Then I verify the Status Code of the API against "200"
    
